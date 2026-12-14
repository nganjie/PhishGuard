package cm.enspd.phishguard.backend.commun;

import org.springframework.http.HttpStatus;

import java.util.List;

/** Erreur métier traduite en réponse HTTP par {@link GestionnaireErreurs}. */
public class ExceptionApi extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final HttpStatus statut;
    private final String code;
    private final List<String> details;

    public ExceptionApi(HttpStatus statut, String code, String message) {
        this(statut, code, message, List.of());
    }

    public ExceptionApi(HttpStatus statut, String code, String message, List<String> details) {
        super(message);
        this.statut = statut;
        this.code = code;
        this.details = List.copyOf(details);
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

    public List<String> details() {
        return details;
    }
}
