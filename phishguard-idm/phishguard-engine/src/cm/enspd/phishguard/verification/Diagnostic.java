package cm.enspd.phishguard.verification;

/** Erreur ou avertissement localisé dans le texte DSL (ligne et colonne comptées à partir de 1). */
public record Diagnostic(Gravite gravite, int ligne, int colonne, String message) {

    public enum Gravite { ERREUR, AVERTISSEMENT }

    @Override
    public String toString() {
        return gravite + " ligne " + ligne + ", colonne " + colonne + " : " + message;
    }
}
