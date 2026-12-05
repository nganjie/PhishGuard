package cm.enspd.phishguard.runtime;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Listes noires chargées en mémoire (une URL ou un domaine par ligne).
 * Les flux publics (PhishTank, OpenPhish, URLhaus) sont téléchargés périodiquement
 * dans le dossier listes/ ; « interne » contient les signalements de l'organisation.
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public class ServiceListesNoires {

    private final Map<SourceListe, Set<String>> entrees = new EnumMap<>(SourceListe.class);

    public ServiceListesNoires() {
        for (SourceListe s : SourceListe.values()) {
            entrees.put(s, ConcurrentHashMap.newKeySet());
        }
    }

    /** Charge listes/phishtank.txt, listes/openphish.txt, listes/urlhaus.txt, listes/interne.txt. */
    public ServiceListesNoires chargerDossier(Path dossier) throws IOException {
        for (SourceListe s : SourceListe.values()) {
            Path f = dossier.resolve(s.name().toLowerCase(Locale.ROOT) + ".txt");
            if (!Files.exists(f)) continue;
            for (String ligne : Files.readAllLines(f, StandardCharsets.UTF_8)) {
                String l = ligne.trim();
                if (!l.isEmpty() && !l.startsWith("#")) ajouter(s, l);
            }
        }
        return this;
    }

    public void ajouter(SourceListe source, String urlOuDomaine) {
        entrees.get(source).add(normaliser(urlOuDomaine));
    }

    public int taille(SourceListe source) {
        return entrees.get(source).size();
    }

    public boolean contient(SourceListe source, ContexteUrl ctx) {
        Set<String> e = entrees.get(source);
        return e.contains(normaliser(ctx.url()))
                || e.contains(ctx.hote())
                || e.contains(ctx.domaineEnregistre());
    }

    private static String normaliser(String s) {
        String r = s.trim().toLowerCase(Locale.ROOT)
                .replaceFirst("^[a-z]+://", "")
                .replaceFirst("^www\\.", "");
        return r.endsWith("/") ? r.substring(0, r.length() - 1) : r;
    }
}
