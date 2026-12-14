package cm.enspd.phishguard.backend.analyse;

import cm.enspd.phishguard.backend.commun.ExceptionApi;
import cm.enspd.phishguard.runtime.Verdict;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cm.enspd.phishguard.backend.config.ProprietesPhishGuard;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

/** Historique paginé et filtré des analyses (F-13) et purge après la durée de conservation. */
@Service
public class ServiceHistorique {

    /** Fuseau du Cameroun : les filtres de date s'entendent en jours locaux. */
    public static final ZoneId FUSEAU = ZoneId.of("Africa/Douala");
    public static final int TAILLE_MAX = 100;

    private static final Logger LOG = LoggerFactory.getLogger(ServiceHistorique.class);

    private final AnalyseRepository analyses;
    private final int retentionJours;

    public ServiceHistorique(AnalyseRepository analyses, ProprietesPhishGuard proprietes) {
        this.analyses = analyses;
        this.retentionJours = proprietes.retentionAnalysesJours();
    }

    public record AnalyseDto(Long id, Instant date, String url, String hote, int score, Verdict verdict,
                             String decision, Canal canal, double dureeMs, UUID versionId,
                             List<RegleDto> regles) { }

    public record RegleDto(String regle, int score, List<String> raisons) { }

    public record PageDto<T>(List<T> contenu, int page, int taille, long totalElements, int totalPages) { }

    @Transactional(readOnly = true)
    public PageDto<AnalyseDto> rechercher(Verdict verdict, LocalDate du, LocalDate au, int page, int taille) {
        if (page < 0) throw ExceptionApi.invalide("page doit être >= 0");
        if (taille < 1 || taille > TAILLE_MAX) throw ExceptionApi.invalide("size doit être entre 1 et " + TAILLE_MAX);
        if (du != null && au != null && au.isBefore(du)) throw ExceptionApi.invalide("au doit être postérieur à du");

        Specification<Analyse> filtre = (racine, requete, cb) -> cb.conjunction();
        if (verdict != null) {
            filtre = filtre.and((racine, requete, cb) -> cb.equal(racine.get("verdict"), verdict));
        }
        if (du != null) {
            Instant debut = du.atStartOfDay(FUSEAU).toInstant();
            filtre = filtre.and((racine, requete, cb) -> cb.greaterThanOrEqualTo(racine.get("dateAnalyse"), debut));
        }
        if (au != null) {
            Instant fin = au.plusDays(1).atStartOfDay(FUSEAU).toInstant();
            filtre = filtre.and((racine, requete, cb) -> cb.lessThan(racine.get("dateAnalyse"), fin));
        }
        Page<Analyse> resultat = analyses.findAll(filtre,
                PageRequest.of(page, taille, Sort.by(Sort.Direction.DESC, "dateAnalyse", "id")));
        List<AnalyseDto> contenu = resultat.getContent().stream().map(a -> new AnalyseDto(
                a.getId(), a.getDateAnalyse(), a.getUrl(), a.getHote(), a.getScore(), a.getVerdict(),
                a.getDecision(), a.getCanal(), a.getDureeMs(), a.getVersionId(),
                a.getDeclenchements().stream()
                        .map(d -> new RegleDto(d.getRegle(), d.getScore(), d.getRaisons())).toList())).toList();
        return new PageDto<>(contenu, page, taille, resultat.getTotalElements(), resultat.getTotalPages());
    }

    /** Minimisation des données : les analyses sont supprimées après la durée de conservation (6 mois). */
    @Scheduled(cron = "0 30 3 * * *", zone = "Africa/Douala")
    @Transactional
    public int purger() {
        int n = analyses.supprimerAvant(Instant.now().minus(retentionJours, ChronoUnit.DAYS));
        if (n > 0) LOG.info("{} analyses de plus de {} jours supprimées.", n, retentionJours);
        return n;
    }
}
