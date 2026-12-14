package cm.enspd.phishguard.backend.commun;

import java.util.List;

/** Format d'erreur commun de l'API (cahier des charges, section 3.7) : {code, message, details}. */
public record ErreurApi(String code, String message, List<String> details) {

    public static ErreurApi de(String code, String message) {
        return new ErreurApi(code, message, List.of());
    }
}
