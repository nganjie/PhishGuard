package cm.enspd.phishguard.backend;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Propositions de règles : vérification de syntaxe, soumission, circuit de validation et droits. */
@AutoConfigureMockMvc
class PropositionIntegrationTest extends BaseIntegration {

    /** Règle déjà présente dans la politique livrée : sa proposition peut être déployée dans la version 1. */
    private static final String REGLE_EXISTANTE = """
            regle ImitationBanque {
                description "Imitation d'une banque, version revue"
                si toutes { imite Afriland distance 1 }
                alors score 60 niveau elevee action bloquer
            }
            """;

    private static final String REGLE_NOUVELLE = """
            regle PaiementUrgent {
                si toutes { url_contient MotsSensibles  extension_parmi [".xyz", ".top"]  sans_https }
                alors score 40 niveau moyenne action alerter
            }
            """;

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

    private ResultActions appeler(MockHttpServletRequestBuilder requete, String jeton, Object corps) throws Exception {
        requete.header("Authorization", "Bearer " + jeton);
        if (corps != null) requete.contentType(MediaType.APPLICATION_JSON).content(json.writeValueAsString(corps));
        return mvc.perform(requete);
    }

    private ObjectNode edition(String titre, String texte, boolean soumettre) {
        return json.createObjectNode().put("titre", titre).put("texteDsl", texte).put("soumettre", soumettre);
    }

    private ObjectNode decision(String statut) {
        return json.createObjectNode().put("statut", statut);
    }

    @Test
    void verificationDeSyntaxeAvecLigneEtColonne() throws Exception {
        String ana = jeton("analyste@test.local", "MotDePasseAna2026");
        JsonNode ok = lire(appeler(post("/api/v1/propositions/syntaxe"), ana,
                json.createObjectNode().put("texteDsl", REGLE_NOUVELLE)).andExpect(status().isOk()));
        assertThat(ok.get("valide").asBoolean()).isTrue();
        assertThat(ok.get("regles").get(0).asText()).isEqualTo("PaiementUrgent");

        JsonNode ko = lire(mvc.perform(post("/api/v1/propositions/syntaxe").header("Authorization", "Bearer " + ana)
                .contentType(MediaType.TEXT_PLAIN).content(REGLE_NOUVELLE.replace("moyenne", "haute")))
                .andExpect(status().isOk()));
        assertThat(ko.get("valide").asBoolean()).isFalse();
        JsonNode d = ko.get("diagnostics").get(0);
        assertThat(d.get("ligne").asInt()).isEqualTo(3);
        assertThat(d.get("gravite").asText()).isEqualTo("ERREUR");

        mvc.perform(post("/api/v1/propositions/syntaxe").contentType(MediaType.TEXT_PLAIN).content("x"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void circuitCompletJusquAuRetrait() throws Exception {
        String ana = jeton("analyste@test.local", "MotDePasseAna2026");
        String dev = jeton("dev@test.local", "MotDePasseDev2026");

        // Un brouillon peut contenir des erreurs ; sa soumission est refusée tant qu'il n'est pas corrigé.
        JsonNode brouillon = lire(appeler(post("/api/v1/propositions"), ana,
                edition("Banque revue", REGLE_EXISTANTE.replace("elevee", "haute"), false))
                .andExpect(status().isCreated()));
        String id = brouillon.get("id").asText();
        assertThat(brouillon.get("statut").asText()).isEqualTo("BROUILLON");

        appeler(put("/api/v1/propositions/" + id), ana, edition("Banque revue", REGLE_EXISTANTE.replace("elevee", "haute"), true))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("DSL_INVALIDE"))
                .andExpect(jsonPath("$.details[0]").value(org.hamcrest.Matchers.startsWith("ligne 4")));
        appeler(put("/api/v1/propositions/" + id), ana, edition("Banque revue", REGLE_EXISTANTE, true))
                .andExpect(status().isOk()).andExpect(jsonPath("$.statut").value("SOUMISE"));
        appeler(put("/api/v1/propositions/" + id), ana, edition("Encore", REGLE_EXISTANTE, false))
                .andExpect(status().isConflict());

        // Droits : l'analyste ne décide pas ; on ne saute pas d'étape.
        appeler(patch("/api/v1/propositions/" + id + "/statut"), ana, decision("EN_REVUE")).andExpect(status().isForbidden());
        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev, decision("VALIDEE")).andExpect(status().isConflict());

        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev, decision("EN_REVUE"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.relecteurId").isNotEmpty());
        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev, decision("VALIDEE"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.dateDecision").isNotEmpty());

        // Déploiement : la version citée doit contenir la règle.
        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev, decision("DEPLOYEE"))
                .andExpect(status().isBadRequest());
        JsonNode versionsListe = lire(appeler(get("/api/v1/politiques/versions"), dev, null).andExpect(status().isOk()));
        String versionId = versionsListe.get(0).get("id").asText();
        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev, decision("DEPLOYEE").put("versionId", versionId))
                .andExpect(status().isOk()).andExpect(jsonPath("$.versionId").value(versionId));
        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev, decision("RETIREE"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.statut").value("RETIREE"));
    }

    @Test
    void refusMotiveVisibleParLAuteurSeulement() throws Exception {
        String ana = jeton("analyste@test.local", "MotDePasseAna2026");
        String dev = jeton("dev@test.local", "MotDePasseDev2026");

        String id = lire(appeler(post("/api/v1/propositions"), ana, edition("Paiement urgent", REGLE_NOUVELLE, true))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.statut").value("SOUMISE"))).get("id").asText();
        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev, decision("EN_REVUE")).andExpect(status().isOk());
        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev, decision("REFUSEE"))
                .andExpect(status().isBadRequest());
        appeler(patch("/api/v1/propositions/" + id + "/statut"), dev,
                decision("REFUSEE").put("motif", "Trop de faux positifs sur les sites .top légitimes"))
                .andExpect(status().isOk());

        // F-12 : l'analyste voit le statut et le motif.
        appeler(get("/api/v1/propositions/" + id), ana, null)
                .andExpect(jsonPath("$.statut").value("REFUSEE"))
                .andExpect(jsonPath("$.motifRefus").value("Trop de faux positifs sur les sites .top légitimes"));
        JsonNode page = lire(appeler(get("/api/v1/propositions").param("statut", "REFUSEE"), ana, null)
                .andExpect(status().isOk()));
        assertThat(page.get("contenu")).anyMatch(p -> p.get("id").asText().equals(id));

        // Un autre utilisateur non développeur ne la voit pas.
        String autre = jeton("analyste2@test.local", "MotDePasseAna2027");
        appeler(get("/api/v1/propositions/" + id), autre, null).andExpect(status().isNotFound());
        JsonNode pageAutre = lire(appeler(get("/api/v1/propositions"), autre, null).andExpect(status().isOk()));
        assertThat(pageAutre.get("contenu")).noneMatch(p -> p.get("id").asText().equals(id));

        // Le développeur voit toutes les propositions ; un développeur ne peut pas en créer.
        appeler(get("/api/v1/propositions/" + id), dev, null).andExpect(status().isOk());
        appeler(post("/api/v1/propositions"), dev, edition("x", REGLE_NOUVELLE, false)).andExpect(status().isForbidden());
    }
}
