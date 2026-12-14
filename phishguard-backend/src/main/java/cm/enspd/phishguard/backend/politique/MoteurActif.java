package cm.enspd.phishguard.backend.politique;

import cm.enspd.phishguard.runtime.MoteurDetection;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Moteur en service, remplacé atomiquement lors de l'activation d'une version (rechargement à chaud).
 * Une analyse lit l'état une seule fois : elle se termine avec l'ancienne version même si une
 * activation a lieu pendant son exécution ; les analyses suivantes utilisent la nouvelle.
 */
@Component
public class MoteurActif {

    /**
     * @param versionId null si le moteur est le code Java généré embarqué (aucune version active en base)
     */
    public record Etat(MoteurDetection moteur, UUID versionId, Integer numero, Instant depuis) { }

    private final AtomicReference<Etat> etat = new AtomicReference<>();

    public Etat etat() {
        Etat e = etat.get();
        if (e == null) throw new IllegalStateException("Moteur de détection pas encore initialisé");
        return e;
    }

    /** Remplace le moteur ; renvoie l'état précédent. */
    public Etat remplacer(MoteurDetection moteur, UUID versionId, Integer numero) {
        return etat.getAndSet(new Etat(moteur, versionId, numero, Instant.now()));
    }
}
