package cm.enspd.phishguard.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Serveur applicatif PhishGuard : API REST /api/v1, alertes SSE, historique, versions de politique
 * rechargées à chaud. Le moteur de détection (code manuel + code généré par Acceleo) est une bibliothèque.
 */
@SpringBootApplication
@ConfigurationPropertiesScan
@EnableScheduling
public class PhishGuardApplication {

    public static void main(String[] args) {
        SpringApplication.run(PhishGuardApplication.class, args);
    }
}
