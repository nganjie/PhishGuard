package cm.enspd.phishguard.evaluation;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Jeu d'URL étiquetées : une ligne « PHISHING url » ou « LEGITIME url », « # » pour un commentaire.
 * CODE ÉCRIT À LA MAIN.
 */
public final class JeuReference {

    /** Chemin du jeu livré, dans le classpath (copie de jeux/urls-reference.txt). */
    public static final String RESSOURCE = "jeux/urls-reference.txt";

    public enum Attendu { PHISHING, LEGITIME }

    public record Cas(Attendu attendu, String url, int ligne) { }

    private JeuReference() { }

    public static List<Cas> lire(String texte) {
        List<Cas> cas = new ArrayList<>();
        String[] lignes = texte.split("\\R", -1);
        for (int i = 0; i < lignes.length; i++) {
            String l = lignes[i].strip();
            if (l.isEmpty() || l.startsWith("#")) continue;
            String[] morceaux = l.split("\\s+", 2);
            if (morceaux.length < 2) {
                throw new IllegalArgumentException("Ligne " + (i + 1) + " : étiquette ou URL manquante (« PHISHING url » ou « LEGITIME url »)");
            }
            Attendu attendu;
            try {
                attendu = Attendu.valueOf(morceaux[0].toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Ligne " + (i + 1) + " : étiquette inconnue « " + morceaux[0]
                        + " » ; attendu : PHISHING ou LEGITIME");
            }
            cas.add(new Cas(attendu, morceaux[1].strip(), i + 1));
        }
        return List.copyOf(cas);
    }

    public static List<Cas> charger(Path fichier) throws IOException {
        return lire(Files.readString(fichier, StandardCharsets.UTF_8));
    }

    /** Jeu livré avec le moteur (classpath). */
    public static List<Cas> embarque() throws IOException {
        try (InputStream in = JeuReference.class.getClassLoader().getResourceAsStream(RESSOURCE)) {
            if (in == null) throw new IOException("Jeu de référence absent du classpath : " + RESSOURCE);
            return lire(new String(in.readAllBytes(), StandardCharsets.UTF_8));
        }
    }

    /** Les seules URL, pour le test de parité Java / JSON. */
    public static List<String> urls(Path fichier) throws IOException {
        return charger(fichier).stream().map(Cas::url).toList();
    }
}
