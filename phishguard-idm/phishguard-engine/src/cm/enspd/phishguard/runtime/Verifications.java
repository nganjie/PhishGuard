package cm.enspd.phishguard.runtime;

import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.Set;

/**
 * Bibliothèque de vérifications appelées par les règles générées.
 * Une méthode par type de condition du métamodèle (ImitationMarque -> imiteMarque, ...).
 * CODE ÉCRIT À LA MAIN (runtime) : la logique fine n'est pas générée.
 */
public final class Verifications {

    private static final Set<String> RACCOURCISSEURS = Set.of(
            "bit.ly", "tinyurl.com", "t.co", "goo.gl", "is.gd", "cutt.ly",
            "ow.ly", "rebrand.ly", "shorturl.at", "rb.gy", "tiny.cc");

    private static volatile ServiceAgeDomaine serviceAge = new ServiceAgeDomaine();
    private static volatile ServiceListesNoires listesNoires = new ServiceListesNoires();

    private Verifications() { }

    public static void configurer(ServiceAgeDomaine age, ServiceListesNoires listes) {
        serviceAge = age;
        listesNoires = listes;
    }

    // ---------------------------------------------------------------- ImitationMarque

    /**
     * Vrai si l'hôte n'est PAS un domaine officiel de la marque mais en contient le nom,
     * ou un nom proche (distance de Levenshtein, chiffres pris pour des lettres : 0range).
     * Pour les noms courts (moins de 5 lettres) on exige le nom exact, sinon trop de faux positifs.
     */
    public static boolean imiteMarque(ContexteUrl ctx, List<String> domainesOfficiels, int distanceMax) {
        String hote = ctx.hote();
        for (String officiel : domainesOfficiels) {
            if (hote.equals(officiel) || hote.endsWith("." + officiel)) {
                return false; // domaine légitime
            }
        }
        String sansExtension = ctx.estIP() ? hote
                : hote.substring(0, hote.length() - ctx.extension().length());
        String[] jetons = normaliser(sansExtension).split("[.\\-_]+");
        for (String officiel : domainesOfficiels) {
            String marque = officiel.substring(0, officiel.indexOf('.'));
            int d = marque.length() >= 5 ? distanceMax : 0;
            for (String jeton : jetons) {
                if (jeton.isEmpty()) continue;
                if (jeton.contains(marque) || levenshtein(jeton, marque) <= d) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Remplace les chiffres utilisés comme lettres (homoglyphes simples). */
    static String normaliser(String s) {
        return s.toLowerCase(Locale.ROOT)
                .replace('0', 'o').replace('1', 'l').replace('3', 'e')
                .replace('4', 'a').replace('5', 's').replace('7', 't');
    }

    static int levenshtein(String a, String b) {
        int[] prec = new int[b.length() + 1];
        int[] cour = new int[b.length() + 1];
        for (int j = 0; j <= b.length(); j++) prec[j] = j;
        for (int i = 1; i <= a.length(); i++) {
            cour[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                int cout = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                cour[j] = Math.min(Math.min(cour[j - 1] + 1, prec[j] + 1), prec[j - 1] + cout);
            }
            int[] t = prec; prec = cour; cour = t;
        }
        return prec[b.length()];
    }

    // ---------------------------------------------------------------- AgeDomaine

    /** Vrai si le domaine a été enregistré il y a moins de {@code joursMax} jours (âge inconnu = faux). */
    public static boolean domaineRecent(ContexteUrl ctx, int joursMax) {
        if (ctx.estIP()) return false;
        OptionalInt age = serviceAge.ageEnJours(ctx.domaineEnregistre());
        return age.isPresent() && age.getAsInt() < joursMax;
    }

    // ---------------------------------------------------------------- ExtensionSuspecte

    public static boolean extensionParmi(ContexteUrl ctx, List<String> extensions) {
        return extensions.contains(ctx.extension());
    }

    // ---------------------------------------------------------------- MotsDansUrl

    public static boolean urlContientMot(ContexteUrl ctx, List<String> mots) {
        String texte = (ctx.hote() + ctx.chemin()).toLowerCase(Locale.ROOT);
        for (String mot : mots) {
            if (texte.contains(mot.toLowerCase(Locale.ROOT))) return true;
        }
        return false;
    }

    // ---------------------------------------------------------------- SansHttps / AdresseIP

    public static boolean sansHttps(ContexteUrl ctx) {
        return !"https".equals(ctx.schema());
    }

    public static boolean hoteEstAdresseIP(ContexteUrl ctx) {
        return ctx.estIP();
    }

    // ---------------------------------------------------------------- LongueurUrl / Raccourcisseur

    public static boolean urlPlusLongueQue(ContexteUrl ctx, int max) {
        return ctx.url().length() > max;
    }

    public static boolean lienRaccourci(ContexteUrl ctx) {
        return RACCOURCISSEURS.contains(ctx.hote());
    }

    // ---------------------------------------------------------------- ListeNoire

    public static boolean presentDansListeNoire(ContexteUrl ctx, SourceListe source) {
        return listesNoires.contient(source, ctx);
    }
}
