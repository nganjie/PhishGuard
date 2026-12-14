package cm.enspd.phishguard.backend.analyse;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Declenchement;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.ResultatAnalyse;
import cm.enspd.phishguard.runtime.Verdict;

import java.time.Instant;
import java.util.List;

/** Verdict renvoyé par l'API et poussé sur le flux d'alertes. */
public record ResultatDto(String url, String hote, int score, Verdict verdict, String decision, double dureeMs,
                          Integer versionPolitique, Instant date, List<RegleDeclenchee> regles) {

    public record RegleDeclenchee(String regle, String description, int score, Niveau niveau,
                                  ActionRegle action, List<String> raisons) {
        static RegleDeclenchee de(Declenchement d) {
            return new RegleDeclenchee(d.regle(), d.description(), d.score(), d.niveau(), d.action(), d.raisons());
        }
    }

    static ResultatDto de(ResultatAnalyse r, Integer versionPolitique, Instant date) {
        return new ResultatDto(r.url(), r.hote(), r.score(), r.verdict(), r.decision(),
                Math.round(r.dureeMs() * 100) / 100.0, versionPolitique, date,
                r.declenchements().stream().map(RegleDeclenchee::de).toList());
    }
}
