package cm.enspd.phishguard.backend.analyse;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Limite le nombre de requêtes par clé (adresse IP) sur une fenêtre d'une minute. */
public class LimiteurDebit {

    private record Fenetre(long minute, int compte) { }

    private final int maximumParMinute;
    private final Map<String, Fenetre> fenetres = new ConcurrentHashMap<>();

    public LimiteurDebit(int maximumParMinute) {
        this.maximumParMinute = maximumParMinute;
    }

    /** Vrai si la requête est acceptée pour cette clé pendant la minute donnée. */
    public boolean autoriser(String cle, long minute) {
        Fenetre f = fenetres.compute(cle, (k, ancienne) ->
                ancienne == null || ancienne.minute() != minute
                        ? new Fenetre(minute, 1)
                        : new Fenetre(minute, ancienne.compte() + 1));
        return f.compte() <= maximumParMinute;
    }

    /** Oublie les fenêtres terminées (appelé périodiquement). */
    public void nettoyer(long minuteCourante) {
        fenetres.values().removeIf(f -> f.minute() < minuteCourante);
    }

    public int maximumParMinute() {
        return maximumParMinute;
    }
}
