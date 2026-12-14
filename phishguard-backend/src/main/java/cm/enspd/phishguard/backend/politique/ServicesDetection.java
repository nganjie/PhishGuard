package cm.enspd.phishguard.backend.politique;

import cm.enspd.phishguard.backend.config.ProprietesPhishGuard;
import cm.enspd.phishguard.runtime.ServiceAgeDomaine;
import cm.enspd.phishguard.runtime.ServiceListesNoires;
import cm.enspd.phishguard.runtime.Verifications;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Services utilisés par les vérifications du moteur : listes noires et âge des domaines. */
@Configuration
public class ServicesDetection {

    private static final Logger LOG = LoggerFactory.getLogger(ServicesDetection.class);

    @Bean
    ServiceListesNoires serviceListesNoires(ProprietesPhishGuard p) throws IOException {
        Path dossier = Path.of(p.listesDossier());
        if (!Files.isDirectory(dossier)) {
            LOG.warn("Dossier des listes noires introuvable : {} (listes vides au démarrage).", dossier.toAbsolutePath());
            return new ServiceListesNoires();
        }
        return new ServiceListesNoires().chargerDossier(dossier);
    }

    @Bean
    ServiceAgeDomaine serviceAgeDomaine(ProprietesPhishGuard p, ServiceListesNoires listes) throws IOException {
        ServiceAgeDomaine ages = new ServiceAgeDomaine(p.rdap())
                .chargerAgesConnus(Path.of(p.listesDossier()).resolve("ages-domaines.txt"));
        Verifications.configurer(ages, listes);
        return ages;
    }
}
