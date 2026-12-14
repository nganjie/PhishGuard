package cm.enspd.phishguard.backend.listenoire;

import cm.enspd.phishguard.backend.audit.ServiceAudit;
import cm.enspd.phishguard.backend.commun.ExceptionApi;
import cm.enspd.phishguard.runtime.ServiceListesNoires;
import cm.enspd.phishguard.runtime.SourceListe;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/**
 * Entrées de liste noire ajoutées par les développeurs : stockées en base et ajoutées aussitôt
 * aux listes en mémoire du moteur (la vérification presentDansListeNoire les voit immédiatement).
 */
@Service
public class ServiceListeNoire {

    /** Domaine ou URL, sans espace ni caractère de contrôle. */
    private static final Pattern VALEUR = Pattern.compile("^(https?://)?[a-z0-9.-]+\\.[a-z]{2,}(:\\d+)?(/\\S*)?$|^(https?://)?\\d{1,3}(\\.\\d{1,3}){3}(:\\d+)?(/\\S*)?$");

    private static final Logger LOG = LoggerFactory.getLogger(ServiceListeNoire.class);

    private final EntreeListeNoireRepository entrees;
    private final ServiceListesNoires listes;
    private final ServiceAudit audit;

    public ServiceListeNoire(EntreeListeNoireRepository entrees, ServiceListesNoires listes, ServiceAudit audit) {
        this.entrees = entrees;
        this.listes = listes;
        this.audit = audit;
    }

    public record EntreeDto(Long id, SourceListe source, String valeur, UUID ajoutePar, Instant dateAjout) {
        static EntreeDto de(EntreeListeNoire e) {
            return new EntreeDto(e.getId(), e.getSource(), e.getValeur(), e.getAjoutePar(), e.getDateAjout());
        }
    }

    /** Les entrées en base complètent les fichiers du dossier listes/ chargés au démarrage. */
    @PostConstruct
    void chargerEntreesEnBase() {
        List<EntreeListeNoire> toutes = entrees.findAll();
        toutes.forEach(e -> listes.ajouter(e.getSource(), e.getValeur()));
        LOG.info("{} entrées de liste noire chargées depuis la base.", toutes.size());
    }

    public EntreeDto ajouter(SourceListe source, String valeurBrute, UUID auteur) {
        if (source == null) throw ExceptionApi.invalide("Source obligatoire (PHISHTANK, OPENPHISH, URLHAUS, INTERNE)");
        String valeur = valeurBrute == null ? "" : valeurBrute.strip().toLowerCase(Locale.ROOT);
        if (valeur.isEmpty() || valeur.length() > 2048 || !VALEUR.matcher(valeur).matches()) {
            throw ExceptionApi.invalide("Valeur attendue : un domaine (ex. faux-site.xyz) ou une URL http(s)");
        }
        if (entrees.existsBySourceAndValeur(source, valeur)) {
            throw ExceptionApi.conflit("Déjà présent dans la liste " + source);
        }
        EntreeListeNoire e;
        try {
            e = entrees.saveAndFlush(new EntreeListeNoire(source, valeur, auteur));
        } catch (DataIntegrityViolationException x) {
            throw ExceptionApi.conflit("Déjà présent dans la liste " + source);
        }
        listes.ajouter(source, valeur);
        audit.enregistrer(auteur, "AJOUT_LISTE_NOIRE", source + " " + valeur);
        return EntreeDto.de(e);
    }

    public List<EntreeDto> lister() {
        return entrees.findAllByOrderByIdDesc().stream().map(EntreeDto::de).toList();
    }
}
