package cm.enspd.phishguard.backend.commun;

import org.springframework.http.HttpStatus;

/** Erreur métier traduite en réponse HTTP par {@link GestionnaireErreurs}. */
public class ExceptionApi extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final HttpStatus statut;
    private final String code;

    public ExceptionApi(HttpStatus statut, String code, String message) {
        super(message);
        this.statut = statut;
        this.code = code;
    }

    public static ExceptionApi introuvable(String message) {
        return new ExceptionApi(HttpStatus.NOT_FOUND, "INTROUVABLE", message);
    }

    public static ExceptionApi conflit(String message) {
        return new ExceptionApi(HttpStatus.CONFLICT, "CONFLIT", message);
    }

    public static ExceptionApi invalide(String message) {
        return new ExceptionApi(HttpStatus.BAD_REQUEST, "REQUETE_INVALIDE", message);
    }

    public HttpStatus statut() {
        return statut;
    }

    public String code() {
        return code;
    }
}
