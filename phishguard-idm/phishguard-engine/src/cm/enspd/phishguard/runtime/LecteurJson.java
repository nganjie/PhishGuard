package cm.enspd.phishguard.runtime;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Lecteur JSON minimal (JDK seul, aucune dépendance), suffisant pour les politiques générées.
 * Objets -> {@code Map<String,Object>} (ordre conservé), tableaux -> {@code List<Object>},
 * nombres entiers -> {@code Long}, autres nombres -> {@code Double}, true/false -> {@code Boolean}.
 * CODE ÉCRIT À LA MAIN (runtime).
 */
final class LecteurJson {

    private final String texte;
    private int pos;

    private LecteurJson(String texte) {
        this.texte = texte;
    }

    static Object lire(String texte) {
        LecteurJson l = new LecteurJson(texte);
        l.espaces();
        Object valeur = l.valeur();
        l.espaces();
        if (l.pos != texte.length()) throw l.erreur("texte inattendu après la fin du document");
        return valeur;
    }

    private Object valeur() {
        if (pos >= texte.length()) throw erreur("fin de texte inattendue");
        char c = texte.charAt(pos);
        return switch (c) {
            case '{' -> objet();
            case '[' -> tableau();
            case '"' -> chaine();
            case 't' -> mot("true", Boolean.TRUE);
            case 'f' -> mot("false", Boolean.FALSE);
            case 'n' -> mot("null", null);
            default -> {
                if (c == '-' || Character.isDigit(c)) yield nombre();
                throw erreur("caractère inattendu '" + c + "'");
            }
        };
    }

    private Map<String, Object> objet() {
        Map<String, Object> m = new LinkedHashMap<>();
        pos++;
        espaces();
        if (suivantEst('}')) return m;
        while (true) {
            espaces();
            if (pos >= texte.length() || texte.charAt(pos) != '"') throw erreur("nom de champ attendu");
            String cle = chaine();
            espaces();
            attendre(':');
            espaces();
            if (m.containsKey(cle)) throw erreur("champ en double : " + cle);
            m.put(cle, valeur());
            espaces();
            if (suivantEst('}')) return m;
            attendre(',');
        }
    }

    private List<Object> tableau() {
        List<Object> l = new ArrayList<>();
        pos++;
        espaces();
        if (suivantEst(']')) return l;
        while (true) {
            espaces();
            l.add(valeur());
            espaces();
            if (suivantEst(']')) return l;
            attendre(',');
        }
    }

    private String chaine() {
        StringBuilder sb = new StringBuilder();
        pos++;
        while (pos < texte.length()) {
            char c = texte.charAt(pos++);
            if (c == '"') return sb.toString();
            if (c != '\\') {
                sb.append(c);
                continue;
            }
            if (pos >= texte.length()) break;
            char e = texte.charAt(pos++);
            switch (e) {
                case '"', '\\', '/' -> sb.append(e);
                case 'b' -> sb.append('\b');
                case 'f' -> sb.append('\f');
                case 'n' -> sb.append('\n');
                case 'r' -> sb.append('\r');
                case 't' -> sb.append('\t');
                case 'u' -> {
                    if (pos + 4 > texte.length()) throw erreur("séquence \\u incomplète");
                    sb.append((char) Integer.parseInt(texte.substring(pos, pos + 4), 16));
                    pos += 4;
                }
                default -> throw erreur("échappement inconnu \\" + e);
            }
        }
        throw erreur("chaîne non terminée");
    }

    private Object nombre() {
        int debut = pos;
        if (texte.charAt(pos) == '-') pos++;
        while (pos < texte.length() && "0123456789.eE+-".indexOf(texte.charAt(pos)) >= 0) pos++;
        String n = texte.substring(debut, pos);
        try {
            if (n.contains(".") || n.contains("e") || n.contains("E")) return Double.parseDouble(n);
            return Long.parseLong(n);
        } catch (NumberFormatException e) {
            throw erreur("nombre invalide " + n);
        }
    }

    private Object mot(String mot, Object valeur) {
        if (!texte.startsWith(mot, pos)) throw erreur("mot inattendu");
        pos += mot.length();
        return valeur;
    }

    private boolean suivantEst(char c) {
        if (pos < texte.length() && texte.charAt(pos) == c) {
            pos++;
            return true;
        }
        return false;
    }

    private void attendre(char c) {
        if (!suivantEst(c)) throw erreur("'" + c + "' attendu");
    }

    private void espaces() {
        while (pos < texte.length() && Character.isWhitespace(texte.charAt(pos))) pos++;
    }

    private IllegalArgumentException erreur(String message) {
        int ligne = 1;
        for (int i = 0; i < Math.min(pos, texte.length()); i++) {
            if (texte.charAt(i) == '\n') ligne++;
        }
        return new IllegalArgumentException("JSON invalide (ligne " + ligne + ") : " + message);
    }
}
