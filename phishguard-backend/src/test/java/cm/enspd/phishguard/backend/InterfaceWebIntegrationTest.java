package cm.enspd.phishguard.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** L'interface web et l'éditeur Monaco sont servis sans authentification, avec une politique CSP stricte. */
@AutoConfigureMockMvc
class InterfaceWebIntegrationTest extends BaseIntegration {

    @Autowired MockMvc mvc;

    @Test
    void pagesEtMonacoServisSansCompte() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk())
                .andExpect(header().string("Content-Security-Policy", containsString("default-src 'self'")));
        mvc.perform(get("/js/app.js")).andExpect(status().isOk());
        mvc.perform(get("/css/phishguard.css")).andExpect(status().isOk());
        mvc.perform(get("/webjars/monaco-editor/min/vs/loader.js")).andExpect(status().isOk());
        mvc.perform(get("/application.yml")).andExpect(status().isUnauthorized());
    }
}
