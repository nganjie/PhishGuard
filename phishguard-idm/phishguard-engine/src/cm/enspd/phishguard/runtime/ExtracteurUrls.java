package cm.enspd.phishguard.runtime;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Extrait les liens d'un message collé (SMS, WhatsApp, e-mail) pour les analyser.
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public final class ExtracteurUrls {

    private static final Pattern LIEN = Pattern.compile(
            "(?i)\\b((?:https?://|www\\.)[^\\s<>\"']+|[a-z0-9][a-z0-9.-]*\\.[a-z]{2,}(?:/[^\\s<>\"']*)?)");

    private ExtracteurUrls() { }

    public static List<String> extraire(String texte) {
        Set<String> liens = new LinkedHashSet<>();
        if (texte == null) return new ArrayList<>();
        Matcher m = LIEN.matcher(texte);
        while (m.find()) {
            String l = m.group(1).replaceAll("[.,;:!?)]+$", "");
            if (l.contains("@")) continue; // adresse e-mail, pas un lien
            liens.add(l);
        }
        return new ArrayList<>(liens);
    }
}
