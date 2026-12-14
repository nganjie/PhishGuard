package cm.enspd.phishguard.backend.commun;

import cm.enspd.phishguard.runtime.PolitiqueInvalideException;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

import java.util.List;

/** Traduit toutes les erreurs en {@link ErreurApi}, sans jamais exposer de trace interne. */
@RestControllerAdvice
public class GestionnaireErreurs {

    private static final Logger LOG = LoggerFactory.getLogger(GestionnaireErreurs.class);

    @ExceptionHandler(ExceptionApi.class)
    ResponseEntity<ErreurApi> metier(ExceptionApi e) {
        return ResponseEntity.status(e.statut()).body(new ErreurApi(e.code(), e.getMessage(), e.details()));
    }

    @ExceptionHandler(org.springframework.dao.OptimisticLockingFailureException.class)
    ResponseEntity<ErreurApi> concurrence(Exception e) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ErreurApi.de("CONFLIT", "Modifiée entre-temps par quelqu'un d'autre : rechargez puis recommencez"));
    }

    @ExceptionHandler(PolitiqueInvalideException.class)
    ResponseEntity<ErreurApi> politique(PolitiqueInvalideException e) {
        return ResponseEntity.badRequest().body(ErreurApi.de("POLITIQUE_INVALIDE", e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ErreurApi> validation(MethodArgumentNotValidException e) {
        List<String> details = e.getBindingResult().getFieldErrors().stream()
                .map(GestionnaireErreurs::decrire).toList();
        return ResponseEntity.badRequest()
                .body(new ErreurApi("REQUETE_INVALIDE", "Données de la requête invalides", details));
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    ResponseEntity<ErreurApi> validationParametres(HandlerMethodValidationException e) {
        List<String> details = e.getAllErrors().stream().map(m -> String.valueOf(m.getDefaultMessage())).toList();
        return ResponseEntity.badRequest()
                .body(new ErreurApi("REQUETE_INVALIDE", "Paramètres de la requête invalides", details));
    }

    @ExceptionHandler({ConstraintViolationException.class, MissingServletRequestParameterException.class,
            MissingServletRequestPartException.class, MethodArgumentTypeMismatchException.class,
            HttpMessageNotReadableException.class, MaxUploadSizeExceededException.class})
    ResponseEntity<ErreurApi> requeteMalFormee(Exception e) {
        String message = switch (e) {
            case MissingServletRequestParameterException m -> "Paramètre manquant : " + m.getParameterName();
            case MissingServletRequestPartException m -> "Fichier manquant : " + m.getRequestPartName();
            case MethodArgumentTypeMismatchException m -> "Valeur invalide pour « " + m.getName() + " »";
            case HttpMessageNotReadableException m -> "Corps de la requête illisible";
            case MaxUploadSizeExceededException m -> "Fichier trop volumineux";
            default -> "Requête invalide";
        };
        return ResponseEntity.badRequest().body(ErreurApi.de("REQUETE_INVALIDE", message));
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ErreurApi> autre(Exception e) {
        if (e instanceof ErrorResponse er) {
            HttpStatusCode statut = er.getStatusCode();
            return ResponseEntity.status(statut)
                    .body(ErreurApi.de("HTTP_" + statut.value(), er.getBody().getTitle()));
        }
        LOG.error("Erreur interne", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ErreurApi.de("ERREUR_INTERNE", "Erreur interne du serveur"));
    }

    private static String decrire(FieldError f) {
        return f.getField() + " : " + f.getDefaultMessage();
    }
}
