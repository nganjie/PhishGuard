package cm.enspd.phishguard.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Classe de base des règles. Les sous-classes sont GÉNÉRÉES par Acceleo :
 * elles appellent super(...) puis verifier(...) pour chaque condition du modèle.
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public abstract class RegleDetection {

    private record VerificationNommee(String libelle, Predicate<ContexteUrl> test) { }

    private final String identifiant;
    private final String description;
    private final int score;
    private final Niveau niveau;
    private final ActionRegle action;
    private final boolean conjonction;
    private final List<VerificationNommee> verifications = new ArrayList<>();

    protected RegleDetection(String identifiant, String description, int score,
                             Niveau niveau, ActionRegle action, boolean conjonction) {
        this.identifiant = identifiant;
        this.description = description;
        this.score = score;
        this.niveau = niveau;
        this.action = action;
        this.conjonction = conjonction;
    }

    protected final void verifier(String libelle, Predicate<ContexteUrl> test) {
        verifications.add(new VerificationNommee(libelle, test));
    }

    /** Évalue la règle ; renvoie le déclenchement avec les raisons, ou vide. */
    public Optional<Declenchement> evaluer(ContexteUrl ctx) {
        List<String> raisons = new ArrayList<>();
        for (VerificationNommee v : verifications) {
            boolean ok = v.test().test(ctx);
            if (ok) {
                raisons.add(v.libelle());
                if (!conjonction) break;          // OU : une seule suffit
            } else if (conjonction) {
                return Optional.empty();          // ET : une seule qui échoue suffit
            }
        }
        if (raisons.isEmpty()) return Optional.empty();
        return Optional.of(new Declenchement(identifiant, description, score, niveau, action, raisons));
    }

    public String identifiant() { return identifiant; }
    public int score() { return score; }
    public Niveau niveau() { return niveau; }
    public ActionRegle action() { return action; }
}
