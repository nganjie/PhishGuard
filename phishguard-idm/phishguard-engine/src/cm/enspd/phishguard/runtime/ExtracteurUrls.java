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

    /** Le lien ne doit pas suivre « @ » : la partie droite d'une adresse e-mail n'est pas un lien. */
    private static final Pattern LIEN = Pattern.compile(
            "(?i)(?<![@\\w.-])((?:https?://|www\\.)[^\\s<>\"']+|[a-z0-9][a-z0-9.-]*\\.[a-z]{2,}(?:/[^\\s<>\"']*)?)");

    private ExtracteurUrls() { }

    public static List<String> extraire(String texte) {
        Set<String> liens = new LinkedHashSet<>();
        if (texte == null) return new ArrayList<>();
        Matcher m = LIEN.matcher(texte);
        while (m.find()) {
            String l = m.group(1).replaceAll("[.,;:!?)]+$", "");
            if (l.contains("@")) continue; // identifiants dans l'URL (user@hote) : traités comme e-mail
            liens.add(l);
        }
        return new ArrayList<>(liens);
    }
}
