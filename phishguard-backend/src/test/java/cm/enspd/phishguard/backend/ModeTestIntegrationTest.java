package cm.enspd.phishguard.backend;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Mode test (F-16) : une version est évaluée sur un jeu d'URL étiquetées, sans changer le moteur en service. */
@AutoConfigureMockMvc
class ModeTestIntegrationTest extends BaseIntegration {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;

    private String jeton() throws Exception {
        String corps = mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON)
                .content("{\"email\":\"dev@test.local\",\"motDePasse\":\"MotDePasseDev2026\"}"))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        return "Bearer " + json.readTree(corps).get("jeton").asText();
    }

    @Test
    void rapportSurLeJeuDeReferenceEtSurUnJeuFourni() throws Exception {
        String jeton = jeton();
        JsonNode versions = json.readTree(mvc.perform(get("/api/v1/politiques/versions").header("Authorization", jeton))
                .andReturn().getResponse().getContentAsString());
        String id = versions.get(versions.size() - 1).get("id").asText();

        mvc.perform(post("/api/v1/politiques/versions/" + id + "/test").header("Authorization", jeton))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.conforme").value(true))
                .andExpect(jsonPath("$.fauxNegatifs").value(0))
                .andExpect(jsonPath("$.legitimesBloques").value(0))
                .andExpect(jsonPath("$.fauxPositifs").value(org.hamcrest.Matchers.greaterThanOrEqualTo(1)));

        JsonNode r = json.readTree(mvc.perform(post("/api/v1/politiques/versions/" + id + "/test").header("Authorization", jeton)
                .contentType(MediaType.TEXT_PLAIN).content("PHISHING https://www.google.com/\nLEGITIME https://www.mtn.cm/"))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString());
        assertThat(r.get("total").asInt()).isEqualTo(2);
        assertThat(r.get("fauxNegatifs").asInt()).isEqualTo(1);
        assertThat(r.get("conforme").asBoolean()).isFalse();

        mvc.perform(post("/api/v1/politiques/versions/" + id + "/test").header("Authorization", jeton)
                .contentType(MediaType.TEXT_PLAIN).content("DOUTEUX https://x.cm"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value(org.hamcrest.Matchers.containsString("Ligne 1")));
        mvc.perform(post("/api/v1/politiques/versions/00000000-0000-0000-0000-000000000000/test").header("Authorization", jeton))
                .andExpect(status().isNotFound());
        mvc.perform(post("/api/v1/politiques/versions/" + id + "/test")).andExpect(status().isUnauthorized());
    }
}
