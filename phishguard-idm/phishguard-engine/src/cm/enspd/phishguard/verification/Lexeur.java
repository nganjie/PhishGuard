package cm.enspd.phishguard.verification;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Découpe le texte selon les terminaux Xtext (org.eclipse.xtext.common.Terminals) de PhishGuardDsl. */
final class Lexeur {

    enum Type { MOT_CLE, ID, INT, STRING, SYMBOLE, FIN }

    record Jeton(Type type, String texte, Object valeur, int ligne, int colonne) {
        boolean est(String motOuSymbole) {
            return (type == Type.MOT_CLE || type == Type.SYMBOLE) && texte.equals(motOuSymbole);
        }

        String decrire() {
            return switch (type) {
                case FIN -> "la fin du texte";
                case STRING -> "la chaîne " + texte;
                default -> "« " + texte + " »";
            };
        }
    }

    /** Mots-clés de la grammaire (un identifiant ne peut pas porter ces noms, comme dans Xtext). */
    static final Set<String> MOTS_CLES = Set.of(
            "politique", "seuils", "suspect", "dangereux", "marque", "domaines", "mots", "regle", "desactivee",
            "description", "si", "alors", "score", "niveau", "action", "imite", "distance", "domaine_recent",
            "jours", "extension_parmi", "url_contient", "sans_https", "hote_ip", "url_longueur", "lien_raccourci",
            "liste_noire", "toutes", "au_moins_une", "faible", "moyenne", "elevee", "critique",
            "journaliser", "alerter", "bloquer", "phishtank", "openphish", "urlhaus", "interne");

    private static final String SYMBOLES = "{}[]=,>";

    private final String texte;
    private final List<Diagnostic> diagnostics;
    private int pos;
    private int ligne = 1;
    private int colonne = 1;

    Lexeur(String texte, List<Diagnostic> diagnostics) {
        this.texte = texte;
        this.diagnostics = diagnostics;
    }

    List<Jeton> jetons() {
        List<Jeton> resultat = new ArrayList<>();
        while (true) {
            ignorerBlancsEtCommentaires();
            if (pos >= texte.length()) {
                resultat.add(new Jeton(Type.FIN, "", null, ligne, colonne));
                return resultat;
            }
            int l = ligne;
            int c = colonne;
            char ch = texte.charAt(pos);
            if (ch == '"' || ch == '\'') {
                Jeton s = chaine(ch, l, c);
                if (s != null) resultat.add(s);
            } else if (Character.isDigit(ch)) {
                int debut = pos;
                while (pos < texte.length() && Character.isDigit(texte.charAt(pos))) avancer();
                String n = texte.substring(debut, pos);
                Object valeur;
                try {
                    valeur = Integer.parseInt(n);
                } catch (NumberFormatException e) {
                    diagnostics.add(new Diagnostic(Diagnostic.Gravite.ERREUR, l, c, "Nombre trop grand : " + n));
                    valeur = Integer.MAX_VALUE;
                }
                resultat.add(new Jeton(Type.INT, n, valeur, l, c));
            } else if (ch == '^' || estDebutId(ch)) {
                int debut = pos;
                boolean echappe = ch == '^';
                if (echappe) avancer();
                if (pos < texte.length() && estDebutId(texte.charAt(pos))) {
                    while (pos < texte.length() && estSuiteId(texte.charAt(pos))) avancer();
                    String brut = texte.substring(debut, pos);
                    String nom = echappe ? brut.substring(1) : brut;
                    Type t = !echappe && MOTS_CLES.contains(brut) ? Type.MOT_CLE : Type.ID;
                    resultat.add(new Jeton(t, nom, nom, l, c));
                } else {
                    diagnostics.add(new Diagnostic(Diagnostic.Gravite.ERREUR, l, c, "Caractère inattendu « ^ »"));
                }
            } else if (SYMBOLES.indexOf(ch) >= 0) {
                avancer();
                resultat.add(new Jeton(Type.SYMBOLE, String.valueOf(ch), null, l, c));
            } else {
                diagnostics.add(new Diagnostic(Diagnostic.Gravite.ERREUR, l, c, "Caractère inattendu « " + ch + " »"));
                avancer();
            }
        }
    }

    private Jeton chaine(char delimiteur, int l, int c) {
        avancer();
        StringBuilder sb = new StringBuilder();
        while (pos < texte.length()) {
            char ch = texte.charAt(pos);
            if (ch == delimiteur) {
                avancer();
                return new Jeton(Type.STRING, delimiteur + sb.toString() + delimiteur, sb.toString(), l, c);
            }
            if (ch == '\\' && pos + 1 < texte.length()) {
                avancer();
                char e = texte.charAt(pos);
                sb.append(switch (e) {
                    case 'n' -> '\n';
                    case 't' -> '\t';
                    case 'r' -> '\r';
                    case 'b' -> '\b';
                    case 'f' -> '\f';
                    default -> e;
                });
                avancer();
                continue;
            }
            sb.append(ch);
            avancer();
        }
        diagnostics.add(new Diagnostic(Diagnostic.Gravite.ERREUR, l, c, "Chaîne non terminée (guillemet fermant manquant)"));
        return null;
    }

    private void ignorerBlancsEtCommentaires() {
        while (pos < texte.length()) {
            char ch = texte.charAt(pos);
            if (Character.isWhitespace(ch)) {
                avancer();
            } else if (texte.startsWith("//", pos)) {
                while (pos < texte.length() && texte.charAt(pos) != '\n') avancer();
            } else if (texte.startsWith("/*", pos)) {
                int l = ligne;
                int c = colonne;
                int fin = texte.indexOf("*/", pos + 2);
                if (fin < 0) {
                    diagnostics.add(new Diagnostic(Diagnostic.Gravite.ERREUR, l, c, "Commentaire /* non fermé"));
                    while (pos < texte.length()) avancer();
                } else {
                    while (pos < fin + 2) avancer();
                }
            } else {
                return;
            }
        }
    }

    private void avancer() {
        if (texte.charAt(pos) == '\n') {
            ligne++;
            colonne = 1;
        } else {
            colonne++;
        }
        pos++;
    }

    private static boolean estDebutId(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_';
    }

    private static boolean estSuiteId(char c) {
        return estDebutId(c) || (c >= '0' && c <= '9');
    }
}
