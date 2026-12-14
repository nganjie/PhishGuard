package cm.enspd.phishguard.backend.utilisateur;

import cm.enspd.phishguard.backend.config.ProprietesPhishGuard;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Crée au démarrage les comptes décrits par la configuration (variables d'environnement)
 * s'ils n'existent pas encore. Un compte sans mot de passe n'est pas créé.
 */
@Component
public class ComptesInitiaux {

    private static final Logger LOG = LoggerFactory.getLogger(ComptesInitiaux.class);
    private static final int LONGUEUR_MINIMALE = 10;

    private final ProprietesPhishGuard proprietes;
    private final UtilisateurRepository utilisateurs;
    private final PasswordEncoder encodeur;

    public ComptesInitiaux(ProprietesPhishGuard proprietes, UtilisateurRepository utilisateurs,
                           PasswordEncoder encodeur) {
        this.proprietes = proprietes;
        this.utilisateurs = utilisateurs;
        this.encodeur = encodeur;
    }

    @PostConstruct
    public void creer() {
        for (ProprietesPhishGuard.CompteInitial c : proprietes.comptesInitiaux()) {
            if (c.motDePasse() == null || c.motDePasse().isBlank() || c.email() == null || c.email().isBlank()) {
                continue;
            }
            if (utilisateurs.existsByEmailIgnoreCase(c.email())) {
                continue;
            }
            if (c.motDePasse().length() < LONGUEUR_MINIMALE) {
                LOG.warn("Compte {} non créé : mot de passe de moins de {} caractères.", c.email(), LONGUEUR_MINIMALE);
                continue;
            }
            utilisateurs.save(new Utilisateur(c.nom(), c.email().strip().toLowerCase(),
                    encodeur.encode(c.motDePasse()), c.role()));
            LOG.info("Compte {} créé ({}).", c.email(), c.role());
        }
    }
}
