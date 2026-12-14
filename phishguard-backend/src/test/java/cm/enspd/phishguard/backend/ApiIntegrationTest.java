package cm.enspd.phishguard.backend;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Parcours de l'API sur une vraie base : analyse, sécurité, rechargement à chaud, listes noires. */
@AutoConfigureMockMvc
class ApiIntegrationTest extends BaseIntegration {

    private static final Path JSON = Path.of("../phishguard-idm/phishguard-engine/src-gen/politiques/ProtectionCameroun.json");
    private static final Path DSL = Path.of("../phishguard-idm/exemples/politique-cameroun.phg");

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;

    private JsonNode lire(ResultActions r) throws Exception {
        return json.readTree(r.andReturn().getResponse().getContentAsString());
    }

    private String jeton(String email, String motDePasse) throws Exception {
        return lire(mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"" + email + "\",\"motDePasse\":\"" + motDePasse + "\"}"))
                .andExpect(status().isOk())).get("jeton").asText();
    }

    private String dev() throws Exception { return jeton("dev@test.local", "MotDePasseDev2026"); }

    private String analyste() throws Exception { return jeton("analyste@test.local", "MotDePasseAna2026"); }

    private JsonNode analyser(String url) throws Exception {
        return lire(mvc.perform(get("/api/v1/analyse").param("url", url)).andExpect(status().isOk()));
    }

    private ResultActions deposer(String jeton, String politique) throws Exception {
        return mvc.perform(multipart("/api/v1/politiques/versions")
                .file(new MockMultipartFile("politique", "p.json", "application/json", politique.getBytes()))
                .file(new MockMultipartFile("dsl", "p.phg", "text/plain", Files.readAllBytes(DSL)))
                .header("Authorization", "Bearer " + jeton));
    }

    private ResultActions activer(String jeton, String id) throws Exception {
        return mvc.perform(post("/api/v1/politiques/versions/" + id + "/activer").header("Authorization", "Bearer " + jeton));
    }

    @Test
    void analysePubliqueAvecRaisonsEtHistorique() throws Exception {
        JsonNode r = analyser("https://mtn-momo-bonus.xyz/login");
        assertThat(r.get("verdict").asText()).isEqualTo("DANGEREUX");
        assertThat(r.get("decision").asText()).isEqualTo("BLOQUER");
        assertThat(r.get("regles").findValuesAsText("regle")).contains("ImitationMobileMoney");
        assertThat(analyser("https://www.mtn.cm/momo").get("verdict").asText()).isEqualTo("SUR");

        mvc.perform(get("/api/v1/analyse").param("url", "pas une url")).andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("REQUETE_INVALIDE"));

        mvc.perform(get("/api/v1/analyses").param("verdict", "DANGEREUX")
                        .header("Authorization", "Bearer " + analyste()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contenu[0].url").value("https://mtn-momo-bonus.xyz/login"));
    }

    @Test
    void messageColleSansLesAdressesEMail() throws Exception {
        JsonNode r = lire(mvc.perform(post("/api/v1/analyse/message").contentType(MediaType.APPLICATION_JSON)
                .content("{\"texte\":\"Gagnez ! https://0range-money.top/verify-pin ou écrivez à aide@orange.cm\"}"))
                .andExpect(status().isOk()));
        assertThat(r.get("nombreLiens").asInt()).isEqualTo(1);
        assertThat(r.get("liens").get(0).get("verdict").asText()).isEqualTo("DANGEREUX");
    }

    @Test
    void controleDAccesParRole() throws Exception {
        mvc.perform(get("/api/v1/analyses")).andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.code").value("NON_AUTHENTIFIE"));
        mvc.perform(get("/api/v1/analyses").header("Authorization", "Bearer jeton.falsifie.xyz"))
                .andExpect(status().isUnauthorized());
        deposer(analyste(), Files.readString(JSON)).andExpect(status().isForbidden())
                .andExpect(jsonPath("$.code").value("ACCES_REFUSE"));
        mvc.perform(post("/api/v1/listes-noires").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"source\":\"INTERNE\",\"valeur\":\"x-test.xyz\"}")
                        .header("Authorization", "Bearer " + analyste()))
                .andExpect(status().isForbidden());
    }

    @Test
    void rechargementAChaudEtRetourArriere() throws Exception {
        String dev = dev();
        String url = "https://mtn-cm.com/recharge";
        String origine = Files.readString(JSON);

        deposer(dev, origine.replaceFirst("sansHttps", "executerCommande"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.code").value("POLITIQUE_INVALIDE"));

        String idA = lire(deposer(dev, origine).andExpect(status().isCreated())).get("id").asText();
        String idB = lire(deposer(dev, origine.replaceFirst("\"seuilSuspect\"\\s*:\\s*40", "\"seuilSuspect\" : 65"))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.active").value(false))).get("id").asText();

        activer(dev, idA).andExpect(status().isOk());
        assertThat(analyser(url).get("verdict").asText()).isEqualTo("SUSPECT");

        int numeroB = lire(activer(dev, idB).andExpect(status().isOk())).get("numero").asInt();
        JsonNode apres = analyser(url);
        assertThat(apres.get("verdict").asText()).as("seuil relevé à 65 sans redémarrage").isEqualTo("SUR");
        assertThat(apres.get("versionPolitique").asInt()).isEqualTo(numeroB);

        activer(dev, idB).andExpect(status().isConflict());
        activer(dev, "00000000-0000-0000-0000-000000000000").andExpect(status().isNotFound());

        activer(dev, idA).andExpect(status().isOk());
        assertThat(analyser(url).get("verdict").asText()).as("retour arrière").isEqualTo("SUSPECT");

        mvc.perform(get("/api/v1/politiques/active").header("Authorization", "Bearer " + analyste()))
                .andExpect(status().isOk()).andExpect(jsonPath("$.version.id").value(idA))
                .andExpect(jsonPath("$.seuilSuspect").value(40));
    }

    @Test
    void listeNoireAppliqueeImmediatement() throws Exception {
        String url = "https://impots-remboursement-test.xyz/payer";
        assertThat(analyser(url).get("regles").findValuesAsText("regle")).doesNotContain("ListeNoireConnue");

        String corps = "{\"source\":\"INTERNE\",\"valeur\":\"impots-remboursement-test.xyz\"}";
        mvc.perform(post("/api/v1/listes-noires").contentType(MediaType.APPLICATION_JSON).content(corps)
                .header("Authorization", "Bearer " + dev())).andExpect(status().isCreated());
        mvc.perform(post("/api/v1/listes-noires").contentType(MediaType.APPLICATION_JSON).content(corps)
                .header("Authorization", "Bearer " + dev())).andExpect(status().isConflict());

        assertThat(analyser(url).get("regles").findValuesAsText("regle")).contains("ListeNoireConnue");
    }

    @Test
    void blocageApresCinqEchecs() throws Exception {
        for (int i = 0; i < 5; i++) {
            mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON)
                    .content("{\"email\":\"blocage@test.local\",\"motDePasse\":\"mauvais\"}"))
                    .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.code").value("IDENTIFIANTS_INVALIDES"));
        }
        mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"email\":\"blocage@test.local\",\"motDePasse\":\"MotDePasseBlo2026\"}"))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.code").value("COMPTE_BLOQUE"));
    }
}
