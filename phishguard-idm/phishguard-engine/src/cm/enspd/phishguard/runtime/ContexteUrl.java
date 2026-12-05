package cm.enspd.phishguard.runtime;

import java.net.URI;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * URL décomposée une seule fois, partagée par toutes les vérifications.
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public final class ContexteUrl {

    private static final Pattern IPV4 = Pattern.compile("^\\d{1,3}(\\.\\d{1,3}){3}$");
    /** Suffixes à deux niveaux courants (ex. com.cm) pour trouver le domaine enregistré. */
    private static final Set<String> SUFFIXES_DOUBLES = Set.of(
            "com.cm", "net.cm", "co.cm", "gov.cm", "org.cm",
            "co.uk", "com.ng", "co.za", "com.gh", "co.ke");

    private final String url;
    private final String schema;
    private final String hote;
    private final String chemin;
    private final String domaineEnregistre;
    private final String extension;

    private ContexteUrl(String url, String schema, String hote, String chemin) {
        this.url = url;
        this.schema = schema;
        this.hote = hote;
        this.chemin = chemin;
        this.domaineEnregistre = calculerDomaineEnregistre(hote);
        int i = hote.lastIndexOf('.');
        this.extension = (i >= 0 && !estAdresseIP(hote)) ? hote.substring(i) : "";
    }

    /** Analyse une URL saisie ou cliquée ; ajoute http:// si le schéma manque. */
    public static ContexteUrl analyser(String brute) {
        if (brute == null || brute.isBlank()) {
            throw new IllegalArgumentException("URL vide");
        }
        String u = brute.trim();
        if (!u.matches("(?i)^[a-z][a-z0-9+.-]*://.*")) {
            u = "http://" + u;
        }
        URI uri;
        try {
            uri = URI.create(u.replace(" ", "%20"));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("URL invalide : " + brute);
        }
        String hote = uri.getHost();
        if (hote == null) {
            throw new IllegalArgumentException("URL sans nom d'hôte : " + brute);
        }
        hote = hote.toLowerCase(Locale.ROOT);
        if (hote.startsWith("[") && hote.endsWith("]")) {
            hote = hote.substring(1, hote.length() - 1);
        }
        if (hote.startsWith("www.")) {
            hote = hote.substring(4);
        }
        String chemin = uri.getRawPath() == null ? "" : uri.getRawPath();
        if (uri.getRawQuery() != null) {
            chemin += "?" + uri.getRawQuery();
        }
        String schema = uri.getScheme() == null ? "http" : uri.getScheme().toLowerCase(Locale.ROOT);
        return new ContexteUrl(u, schema, hote, chemin);
    }

    static boolean estAdresseIP(String h) {
        return IPV4.matcher(h).matches() || h.contains(":");
    }

    private static String calculerDomaineEnregistre(String h) {
        if (estAdresseIP(h)) {
            return h;
        }
        String[] p = h.split("\\.");
        if (p.length <= 2) {
            return h;
        }
        String deuxDerniers = p[p.length - 2] + "." + p[p.length - 1];
        int n = SUFFIXES_DOUBLES.contains(deuxDerniers) ? 3 : 2;
        StringBuilder sb = new StringBuilder();
        for (int i = p.length - n; i < p.length; i++) {
            if (sb.length() > 0) sb.append('.');
            sb.append(p[i]);
        }
        return sb.toString();
    }

    public String url() { return url; }
    public String schema() { return schema; }
    /** Nom d'hôte en minuscules, sans « www. ». */
    public String hote() { return hote; }
    public String chemin() { return chemin; }
    /** Domaine réellement enregistré (ex. « mtn-bonus.xyz » pour « login.mtn-bonus.xyz »). */
    public String domaineEnregistre() { return domaineEnregistre; }
    /** Extension avec le point, ex. « .xyz ». */
    public String extension() { return extension; }
    public boolean estIP() { return estAdresseIP(hote); }
}
