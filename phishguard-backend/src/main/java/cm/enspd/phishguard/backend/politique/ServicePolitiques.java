package cm.enspd.phishguard.backend.politique;

import cm.enspd.phishguard.backend.audit.ServiceAudit;
import cm.enspd.phishguard.backend.commun.ExceptionApi;
import cm.enspd.phishguard.evaluation.EvaluateurPolitique;
import cm.enspd.phishguard.evaluation.JeuReference;
import cm.enspd.phishguard.runtime.ChargeurPolitique;
import cm.enspd.phishguard.runtime.MoteurDetection;
import cm.enspd.phishguard.runtime.RegleDetection;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * Dépôt, activation et retour arrière des versions de politique (exigences F-10 et F-11).
 * Le JSON est entièrement validé par {@link ChargeurPolitique} au dépôt et à l'activation :
 * une politique invalide ne remplace jamais le moteur en service.
 */
@Service
public class ServicePolitiques {

    private final VersionPolitiqueRepository versions;
    private final MoteurActif moteurActif;
    private final ServiceAudit audit;
    private final TransactionTemplate transaction;

    public ServicePolitiques(VersionPolitiqueRepository versions, MoteurActif moteurActif, ServiceAudit audit,
                             PlatformTransactionManager transactions) {
        this.versions = versions;
        this.moteurActif = moteurActif;
        this.audit = audit;
        this.transaction = new TransactionTemplate(transactions);
    }

    public record VersionDto(UUID id, int numero, String nomPolitique, int nombreRegles, boolean active,
                             Instant dateDepot, UUID deposeePar, Instant dateActivation, UUID deployeePar) {
        static VersionDto de(VersionPolitique v) {
            return new VersionDto(v.getId(), v.getNumero(), v.getNomPolitique(), v.getNombreRegles(), v.isActive(),
                    v.getDateDepot(), v.getDeposeePar(), v.getDateActivation(), v.getDeployeePar());
        }
    }

    public record RegleDto(String identifiant, int score, String niveau, String action) {
        static RegleDto de(RegleDetection r) {
            return new RegleDto(r.identifiant(), r.score(), r.niveau().name(), r.action().name());
        }
    }

    public record PolitiqueActiveDto(VersionDto version, String nomPolitique, int seuilSuspect, int seuilDangereux,
                                     Instant enServiceDepuis, List<RegleDto> regles, String texteDsl) { }

    /** Enregistre une nouvelle version (inactive) après validation complète du JSON. */
    public synchronized VersionDto deposer(String politiqueJson, String texteDsl, UUID auteur) {
        if (politiqueJson == null || politiqueJson.isBlank()) throw ExceptionApi.invalide("Politique JSON vide");
        if (texteDsl == null || texteDsl.isBlank()) throw ExceptionApi.invalide("Texte DSL de la version vide");
        MoteurDetection moteur = ChargeurPolitique.depuisTexte(politiqueJson);
        VersionPolitique v = transaction.execute(s -> versions.save(new VersionPolitique(
                versions.numeroMaximal() + 1, moteur.politique(), moteur.regles().size(),
                texteDsl, politiqueJson, auteur)));
        audit.enregistrer(auteur, "DEPOT_VERSION", "version " + v.getNumero());
        return VersionDto.de(v);
    }

    /** Active une version (ou revient à une version antérieure) et remplace le moteur à chaud. */
    public synchronized VersionDto activer(UUID id, UUID developpeur) {
        VersionPolitique cible = versions.findById(id)
                .orElseThrow(() -> ExceptionApi.introuvable("Version de politique inconnue : " + id));
        if (cible.isActive()) throw ExceptionApi.conflit("La version " + cible.getNumero() + " est déjà active");

        MoteurDetection moteur = ChargeurPolitique.depuisTexte(cible.getPolitiqueJson());
        Integer numeroPrecedent = versions.findByActiveTrue().map(VersionPolitique::getNumero).orElse(null);

        VersionPolitique activee = transaction.execute(s -> {
            versions.desactiverToutes();
            VersionPolitique v = versions.findById(id).orElseThrow();
            v.activer(developpeur);
            return versions.saveAndFlush(v);
        });
        moteurActif.remplacer(moteur, activee.getId(), activee.getNumero());

        boolean retour = numeroPrecedent != null && activee.getNumero() < numeroPrecedent;
        audit.enregistrer(developpeur, retour ? "RETOUR_ARRIERE" : "ACTIVATION_VERSION",
                "version " + activee.getNumero() + (numeroPrecedent == null ? "" : " (avant : " + numeroPrecedent + ")"));
        return VersionDto.de(activee);
    }

    /** Taille maximale d'un jeu d'URL fourni par le développeur. */
    static final int CAS_MAX = 500;

    /**
     * Mode test (F-16) : évalue une version sur le jeu d'URL de référence (ou sur le jeu étiqueté fourni),
     * sans toucher au moteur en service.
     */
    public EvaluateurPolitique.Rapport tester(UUID id, String jeuFourni) {
        VersionPolitique v = versions.findById(id)
                .orElseThrow(() -> ExceptionApi.introuvable("Version de politique inconnue : " + id));
        List<JeuReference.Cas> jeu;
        try {
            jeu = jeuFourni == null || jeuFourni.isBlank() ? JeuReference.embarque() : JeuReference.lire(jeuFourni);
        } catch (IllegalArgumentException e) {
            throw ExceptionApi.invalide("Jeu d'URL invalide — " + e.getMessage());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        if (jeu.isEmpty()) throw ExceptionApi.invalide("Jeu d'URL vide");
        if (jeu.size() > CAS_MAX) throw ExceptionApi.invalide("Jeu d'URL de plus de " + CAS_MAX + " lignes");
        return EvaluateurPolitique.evaluer(ChargeurPolitique.depuisTexte(v.getPolitiqueJson()), jeu);
    }

    public List<VersionDto> lister() {
        return versions.findAllByOrderByNumeroDesc().stream().map(VersionDto::de).toList();
    }

    public PolitiqueActiveDto active() {
        MoteurActif.Etat etat = moteurActif.etat();
        MoteurDetection m = etat.moteur();
        VersionDto version = null;
        String dsl = null;
        if (etat.versionId() != null) {
            VersionPolitique v = transaction.execute(s -> {
                VersionPolitique trouvee = versions.findById(etat.versionId()).orElseThrow();
                trouvee.getTexteDsl();
                return trouvee;
            });
            version = VersionDto.de(v);
            dsl = v.getTexteDsl();
        }
        return new PolitiqueActiveDto(version, m.politique(), m.seuilSuspect(), m.seuilDangereux(), etat.depuis(),
                m.regles().stream().map(RegleDto::de).toList(), dsl);
    }
}
