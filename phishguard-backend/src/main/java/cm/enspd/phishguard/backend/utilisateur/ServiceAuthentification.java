package cm.enspd.phishguard.backend.utilisateur;

import cm.enspd.phishguard.backend.audit.ServiceAudit;
import cm.enspd.phishguard.backend.commun.ExceptionApi;
import cm.enspd.phishguard.backend.config.ProprietesPhishGuard;
import cm.enspd.phishguard.backend.config.ServiceJeton;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;

/**
 * Connexion par e-mail et mot de passe (BCrypt) ; blocage temporaire après trop d'échecs
 * (cahier des charges : 5 tentatives puis 15 minutes).
 */
@Service
public class ServiceAuthentification {

    private final UtilisateurRepository utilisateurs;
    private final PasswordEncoder encodeur;
    private final ServiceJeton jetons;
    private final ServiceAudit audit;
    private final ProprietesPhishGuard.Securite securite;
    /** Empreinte factice : le temps de réponse ne révèle pas si l'e-mail existe. */
    private final String empreinteFactice;

    public ServiceAuthentification(UtilisateurRepository utilisateurs, PasswordEncoder encodeur,
                                   ServiceJeton jetons, ServiceAudit audit, ProprietesPhishGuard proprietes) {
        this.utilisateurs = utilisateurs;
        this.encodeur = encodeur;
        this.jetons = jetons;
        this.audit = audit;
        this.securite = proprietes.securite();
        this.empreinteFactice = encodeur.encode(java.util.UUID.randomUUID().toString());
    }

    public record Connexion(ServiceJeton.Jeton jeton, Utilisateur utilisateur) { }

    @Transactional(noRollbackFor = ExceptionApi.class)
    public Connexion connecter(String email, String motDePasse) {
        Instant maintenant = Instant.now();
        Optional<Utilisateur> trouve = utilisateurs.findByEmailIgnoreCase(email.strip());
        if (trouve.isEmpty()) {
            encodeur.matches(motDePasse, empreinteFactice);
            throw identifiantsInvalides();
        }
        Utilisateur u = trouve.get();
        if (u.estBloque(maintenant)) {
            throw new ExceptionApi(HttpStatus.UNAUTHORIZED, "COMPTE_BLOQUE",
                    "Compte temporairement bloqué après trop d'échecs ; réessayez plus tard");
        }
        if (!encodeur.matches(motDePasse, u.getMotDePasseHash()) || !u.isActif()) {
            if (u.enregistrerEchec(securite.tentativesAvantBlocage(), maintenant.plus(securite.dureeBlocage()))) {
                audit.enregistrer(u.getId(), "BLOCAGE_COMPTE", u.getEmail());
            }
            throw identifiantsInvalides();
        }
        u.enregistrerSucces();
        return new Connexion(jetons.emettre(u), u);
    }

    private static ExceptionApi identifiantsInvalides() {
        return new ExceptionApi(HttpStatus.UNAUTHORIZED, "IDENTIFIANTS_INVALIDES", "E-mail ou mot de passe incorrect");
    }
}
