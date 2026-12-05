package cm.enspd.phishguard.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Moteur de base : évalue toutes les règles, additionne les scores, décide.
 * La sous-classe concrète (liste des règles, seuils) est GÉNÉRÉE par Acceleo.
 *
 * Décision :
 *  - score total = somme des scores des règles déclenchées, plafonnée à 100 ;
 *  - verdict : DANGEREUX si score >= seuilDangereux, SUSPECT si score >= seuilSuspect, sinon SUR ;
 *  - BLOQUER seulement si une règle demande le blocage ET que le verdict est DANGEREUX
 *    (sinon on alerte : un seul indice ne suffit pas à bloquer un site).
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public abstract class MoteurDetection {

    private final String politique;
    private final int seuilSuspect;
    private final int seuilDangereux;
    private final List<RegleDetection> regles = new ArrayList<>();

    protected MoteurDetection(String politique, int seuilSuspect, int seuilDangereux) {
        this.politique = politique;
        this.seuilSuspect = seuilSuspect;
        this.seuilDangereux = seuilDangereux;
    }

    protected final void enregistrer(RegleDetection r) {
        regles.add(r);
    }

    /** Point d'extension (zone protégée dans la classe générée). */
    protected boolean estListeBlanche(ContexteUrl ctx) {
        return false;
    }

    public ResultatAnalyse analyser(String url) {
        long debut = System.nanoTime();
        ContexteUrl ctx = ContexteUrl.analyser(url);
        List<Declenchement> declenchements = new ArrayList<>();
        if (!estListeBlanche(ctx)) {
            for (RegleDetection r : regles) {
                Optional<Declenchement> d = r.evaluer(ctx);
                d.ifPresent(declenchements::add);
            }
        }
        int score = Math.min(100, declenchements.stream().mapToInt(Declenchement::score).sum());
        Verdict verdict = score >= seuilDangereux ? Verdict.DANGEREUX
                : score >= seuilSuspect ? Verdict.SUSPECT : Verdict.SUR;

        boolean demandeBlocage = declenchements.stream().anyMatch(d -> d.action() == ActionRegle.BLOQUER);
        String decision;
        if (verdict == Verdict.DANGEREUX && demandeBlocage) {
            decision = "BLOQUER";
        } else if (verdict != Verdict.SUR) {
            decision = "ALERTER";
        } else if (!declenchements.isEmpty()) {
            decision = "JOURNALISER";
        } else {
            decision = "AUTORISER";
        }
        double duree = (System.nanoTime() - debut) / 1_000_000.0;
        return new ResultatAnalyse(ctx.url(), ctx.hote(), score, verdict, decision,
                Collections.unmodifiableList(declenchements), duree);
    }

    public String politique() { return politique; }
    public int seuilSuspect() { return seuilSuspect; }
    public int seuilDangereux() { return seuilDangereux; }
    public List<RegleDetection> regles() { return Collections.unmodifiableList(regles); }
}
