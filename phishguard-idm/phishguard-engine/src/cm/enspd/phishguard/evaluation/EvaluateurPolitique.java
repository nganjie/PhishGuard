package cm.enspd.phishguard.evaluation;

import cm.enspd.phishguard.evaluation.JeuReference.Attendu;
import cm.enspd.phishguard.evaluation.JeuReference.Cas;
import cm.enspd.phishguard.runtime.Declenchement;
import cm.enspd.phishguard.runtime.MoteurDetection;
import cm.enspd.phishguard.runtime.ResultatAnalyse;
import cm.enspd.phishguard.runtime.Verdict;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Mode test (F-16) : évalue une politique sur un jeu d'URL étiquetées, avant son déploiement.
 * Critère d'acceptation du cahier des charges : toutes les URL de phishing obtiennent au moins SUSPECT
 * et aucun site légitime n'est bloqué.
 * CODE ÉCRIT À LA MAIN.
 */
public final class EvaluateurPolitique {

    public enum Classement { CORRECT, FAUX_POSITIF, FAUX_NEGATIF }

    public record ResultatCas(Attendu attendu, String url, Verdict verdict, int score, String decision,
                              List<String> regles, Classement classement, boolean legitimeBloque) { }

    public record Rapport(String politique, int total, int phishing, int legitimes, int detectes,
                          int fauxNegatifs, int fauxPositifs, int legitimesBloques, double tauxDetection,
                          boolean conforme, List<String> reglesJamaisDeclenchees, List<ResultatCas> cas) { }

    private EvaluateurPolitique() { }

    public static Rapport evaluer(MoteurDetection moteur, List<Cas> jeu) {
        List<ResultatCas> cas = new ArrayList<>();
        Set<String> declenchees = new TreeSet<>();
        int phishing = 0, detectes = 0, fn = 0, fp = 0, bloques = 0;
        for (Cas c : jeu) {
            ResultatAnalyse r = moteur.analyser(c.url());
            List<String> regles = r.declenchements().stream().map(Declenchement::regle).toList();
            declenchees.addAll(regles);
            boolean signale = r.verdict() != Verdict.SUR;
            boolean bloque = c.attendu() == Attendu.LEGITIME && "BLOQUER".equals(r.decision());
            Classement classement;
            if (c.attendu() == Attendu.PHISHING) {
                phishing++;
                if (signale) detectes++;
                classement = signale ? Classement.CORRECT : Classement.FAUX_NEGATIF;
                if (!signale) fn++;
            } else {
                classement = signale ? Classement.FAUX_POSITIF : Classement.CORRECT;
                if (signale) fp++;
                if (bloque) bloques++;
            }
            cas.add(new ResultatCas(c.attendu(), c.url(), r.verdict(), r.score(), r.decision(), regles, classement, bloque));
        }
        Set<String> jamais = new TreeSet<>();
        moteur.regles().forEach(r -> jamais.add(r.identifiant()));
        jamais.removeAll(declenchees);
        double taux = phishing == 0 ? 1.0 : Math.round(1000.0 * detectes / phishing) / 1000.0;
        return new Rapport(moteur.politique(), jeu.size(), phishing, jeu.size() - phishing, detectes, fn, fp, bloques,
                taux, fn == 0 && bloques == 0, List.copyOf(jamais), List.copyOf(cas));
    }
}
