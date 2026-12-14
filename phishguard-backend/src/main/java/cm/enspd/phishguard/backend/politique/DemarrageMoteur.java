package cm.enspd.phishguard.backend.politique;

import cm.enspd.phishguard.runtime.ChargeurPolitique;
import cm.enspd.phishguard.runtime.MoteurDetection;
import cm.enspd.phishguard.runtime.ServiceAgeDomaine;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Met un moteur en service avant que le serveur n'accepte des requêtes :
 * <ol>
 *   <li>la version active en base, si elle existe ;</li>
 *   <li>sinon, au tout premier démarrage, la politique embarquée dans le moteur
 *       (JSON produit par Acceleo + texte DSL), enregistrée comme version 1 et activée ;</li>
 *   <li>en dernier recours, le moteur Java généré, compilé avec le serveur.</li>
 * </ol>
 */
@Component
public class DemarrageMoteur {

    static final String POLITIQUE_EMBARQUEE = "politiques/ProtectionCameroun.json";
    public static final String DSL_EMBARQUE = "exemples/politique-cameroun.phg";
    static final String MOTEUR_GENERE = "cm.enspd.phishguard.generated.ProtectionCamerounMoteur";

    private static final Logger LOG = LoggerFactory.getLogger(DemarrageMoteur.class);

    private final VersionPolitiqueRepository versions;
    private final ServicePolitiques politiques;
    private final MoteurActif moteurActif;

    /** {@code ages} est demandé pour que les vérifications soient configurées avant tout chargement. */
    public DemarrageMoteur(VersionPolitiqueRepository versions, ServicePolitiques politiques,
                           MoteurActif moteurActif, ServiceAgeDomaine ages) {
        this.versions = versions;
        this.politiques = politiques;
        this.moteurActif = moteurActif;
    }

    @PostConstruct
    public void demarrer() {
        var active = versions.findByActiveTrue();
        if (active.isPresent()) {
            VersionPolitique v = active.get();
            try {
                moteurActif.remplacer(ChargeurPolitique.depuisTexte(v.getPolitiqueJson()), v.getId(), v.getNumero());
                LOG.info("Politique {} version {} en service ({} règles).", v.getNomPolitique(), v.getNumero(),
                        v.getNombreRegles());
                return;
            } catch (RuntimeException e) {
                LOG.error("Version active {} illisible : moteur généré utilisé à la place.", v.getNumero(), e);
                moteurActif.remplacer(moteurGenere(), null, null);
                return;
            }
        }
        if (versions.count() == 0) {
            try {
                String json = lire(POLITIQUE_EMBARQUEE);
                String dsl = lire(DSL_EMBARQUE);
                var v = politiques.deposer(json, dsl, null);
                politiques.activer(v.id(), null);
                LOG.info("Premier démarrage : politique embarquée enregistrée comme version 1 et activée.");
                return;
            } catch (IOException | RuntimeException e) {
                LOG.error("Politique embarquée inutilisable : moteur généré utilisé à la place.", e);
            }
        } else {
            LOG.warn("Aucune version active en base : moteur Java généré en service.");
        }
        moteurActif.remplacer(moteurGenere(), null, null);
    }

    private static String lire(String ressource) throws IOException {
        return new ClassPathResource(ressource).getContentAsString(StandardCharsets.UTF_8);
    }

    private static MoteurDetection moteurGenere() {
        try {
            return (MoteurDetection) Class.forName(MOTEUR_GENERE).getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Moteur généré introuvable : " + MOTEUR_GENERE, e);
        }
    }
}
