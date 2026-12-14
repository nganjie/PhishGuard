package cm.enspd.phishguard.backend.config;

import cm.enspd.phishguard.backend.utilisateur.Role;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.util.List;

/** Propriétés « phishguard.* » de application.yml (valeurs sensibles fournies par l'environnement). */
@ConfigurationProperties("phishguard")
public record ProprietesPhishGuard(
        String listesDossier,
        boolean rdap,
        Jwt jwt,
        Securite securite,
        int retentionAnalysesJours,
        List<CompteInitial> comptesInitiaux) {

    public record Jwt(String secret, Duration duree) { }

    public record Securite(int tentativesAvantBlocage, Duration dureeBlocage,
                           int analysesParMinute, List<String> originesAutorisees) { }

    public record CompteInitial(String nom, String email, String motDePasse, Role role) { }

    public List<CompteInitial> comptesInitiaux() {
        return comptesInitiaux == null ? List.of() : comptesInitiaux;
    }
}
