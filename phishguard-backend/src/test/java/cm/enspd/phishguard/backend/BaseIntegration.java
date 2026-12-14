package cm.enspd.phishguard.backend;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.DockerClientFactory;
import org.testcontainers.containers.PostgreSQLContainer;

/**
 * Base des tests d'intégration sur un vrai PostgreSQL 16 :
 * 1. PHISHGUARD_TEST_DB_URL (+ _UTILISATEUR, _MOT_DE_PASSE) si défini, base existante et vide ;
 * 2. sinon un conteneur Testcontainers si Docker est disponible ;
 * 3. sinon les tests sont ignorés (signalés « skipped »), jamais en échec.
 */
@SpringBootTest(properties = {
        "phishguard.jwt.secret=secret-de-test-uniquement-0123456789abcdef",
        "phishguard.securite.analyses-par-minute=100000",
        "phishguard.comptes-initiaux[0].nom=Dev Test",
        "phishguard.comptes-initiaux[0].email=dev@test.local",
        "phishguard.comptes-initiaux[0].mot-de-passe=MotDePasseDev2026",
        "phishguard.comptes-initiaux[0].role=DEVELOPPEUR",
        "phishguard.comptes-initiaux[1].nom=Analyste Test",
        "phishguard.comptes-initiaux[1].email=analyste@test.local",
        "phishguard.comptes-initiaux[1].mot-de-passe=MotDePasseAna2026",
        "phishguard.comptes-initiaux[1].role=ANALYSTE",
        "phishguard.comptes-initiaux[2].nom=Victime Test",
        "phishguard.comptes-initiaux[2].email=blocage@test.local",
        "phishguard.comptes-initiaux[2].mot-de-passe=MotDePasseBlo2026",
        "phishguard.comptes-initiaux[2].role=ANALYSTE",
        "phishguard.comptes-initiaux[3].nom=Second Analyste",
        "phishguard.comptes-initiaux[3].email=analyste2@test.local",
        "phishguard.comptes-initiaux[3].mot-de-passe=MotDePasseAna2027",
        "phishguard.comptes-initiaux[3].role=ANALYSTE"
})
public abstract class BaseIntegration {

    private static final String URL_EXTERNE = System.getenv("PHISHGUARD_TEST_DB_URL");
    private static PostgreSQLContainer<?> conteneur;

    @BeforeAll
    static void baseDisponible() {
        if (URL_EXTERNE != null && !URL_EXTERNE.isBlank()) return;
        boolean docker;
        try {
            docker = DockerClientFactory.instance().isDockerAvailable();
        } catch (RuntimeException e) {
            docker = false;
        }
        Assumptions.assumeTrue(docker, "Ni PHISHGUARD_TEST_DB_URL ni Docker : tests d'intégration ignorés");
        demarrerConteneur();
    }

    private static synchronized void demarrerConteneur() {
        if (conteneur == null) {
            conteneur = new PostgreSQLContainer<>("postgres:16-alpine");
            conteneur.start();
        }
    }

    @DynamicPropertySource
    static void base(DynamicPropertyRegistry r) {
        if (URL_EXTERNE != null && !URL_EXTERNE.isBlank()) {
            r.add("spring.datasource.url", () -> URL_EXTERNE);
            r.add("spring.datasource.username", () -> System.getenv().getOrDefault("PHISHGUARD_TEST_DB_UTILISATEUR", "phishguard"));
            r.add("spring.datasource.password", () -> System.getenv().getOrDefault("PHISHGUARD_TEST_DB_MOT_DE_PASSE", ""));
        } else {
            r.add("spring.datasource.url", () -> conteneur.getJdbcUrl());
            r.add("spring.datasource.username", () -> conteneur.getUsername());
            r.add("spring.datasource.password", () -> conteneur.getPassword());
        }
    }
}
