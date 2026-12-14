package cm.enspd.phishguard.runtime;

/**
 * Politique JSON refusée par {@link ChargeurPolitique} : le moteur en service n'est pas remplacé.
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public class PolitiqueInvalideException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public PolitiqueInvalideException(String message) {
        super("Politique invalide : " + message);
    }
}
