package cm.enspd.phishguard.verification;

import java.util.List;

/**
 * Résultat de la vérification d'un texte DSL.
 * @param regles noms des règles déclarées dans le texte, dans l'ordre
 */
public record RapportVerification(boolean valide, List<Diagnostic> diagnostics, List<String> regles) {

    public List<Diagnostic> erreurs() {
        return diagnostics.stream().filter(d -> d.gravite() == Diagnostic.Gravite.ERREUR).toList();
    }
}
