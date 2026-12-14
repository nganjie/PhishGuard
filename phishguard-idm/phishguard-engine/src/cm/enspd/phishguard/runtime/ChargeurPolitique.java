package cm.enspd.phishguard.runtime;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Construit un moteur de détection à partir de la politique JSON produite par le gabarit Acceleo
 * {@code politiqueJson.mtl}. Les règles obtenues sont les mêmes que celles du code Java généré
 * (même modèle moteur.xmi) : la politique peut donc être remplacée à chaud, sans recompiler.
 *
 * <p>Le fichier est entièrement vérifié avant de construire le moteur : une politique invalide
 * lève {@link PolitiqueInvalideException} et ne remplace jamais le moteur en service.
 *
 * <p>Les arguments des vérifications reprennent ceux du PSM :
 * {@code Referentiels.<NOM>} (liste du champ « referentiels »), {@code SourceListe.<SOURCE>}, ou un entier.
 * CODE ÉCRIT À LA MAIN (runtime).
 */
public final class ChargeurPolitique {

    /** Version du format écrit par le gabarit Acceleo. */
    public static final String FORMAT = "phishguard-politique/1";

    private static final String PREFIXE_REFERENTIEL = "Referentiels.";
    private static final String PREFIXE_SOURCE = "SourceListe.";

    private ChargeurPolitique() { }

    /** Lit et vérifie un fichier de politique JSON (UTF-8). */
    public static MoteurDetection charger(Path fichier) throws IOException {
        return depuisTexte(Files.readString(fichier, StandardCharsets.UTF_8));
    }

    /** Vérifie une politique JSON et construit le moteur correspondant. */
    public static MoteurDetection depuisTexte(String json) {
        Object racine;
        try {
            racine = LecteurJson.lire(json);
        } catch (IllegalArgumentException e) {
            throw new PolitiqueInvalideException(e.getMessage());
        }
        Map<String, Object> politique = objet(racine, "document");

        String format = texte(politique, "format", "document");
        if (!FORMAT.equals(format)) {
            throw new PolitiqueInvalideException("format « " + format + " » non pris en charge (attendu " + FORMAT + ")");
        }
        String nom = texte(politique, "politique", "document");
        int seuilSuspect = entier(politique, "seuilSuspect", "document");
        int seuilDangereux = entier(politique, "seuilDangereux", "document");
        if (seuilSuspect < 0 || seuilSuspect >= seuilDangereux || seuilDangereux > 100) {
            throw new PolitiqueInvalideException("seuils incohérents : " + seuilSuspect + " / " + seuilDangereux
                    + " (attendu 0 <= suspect < dangereux <= 100)");
        }

        Map<String, List<String>> referentiels = lireReferentiels(objet(politique.get("referentiels"), "referentiels"));

        MoteurCharge moteur = new MoteurCharge(nom, seuilSuspect, seuilDangereux);
        Set<String> identifiants = new HashSet<>();
        List<Object> regles = liste(politique.get("regles"), "regles");
        for (int i = 0; i < regles.size(); i++) {
            RegleChargee r = lireRegle(objet(regles.get(i), "regles[" + i + "]"), i, referentiels);
            if (!identifiants.add(r.identifiant())) {
                throw new PolitiqueInvalideException("règle en double : " + r.identifiant());
            }
            moteur.ajouter(r);
        }
        return moteur;
    }

    // ------------------------------------------------------------------ lecture des éléments

    private static Map<String, List<String>> lireReferentiels(Map<String, Object> champ) {
        Map<String, List<String>> refs = new LinkedHashMap<>();
        for (Map.Entry<String, Object> e : champ.entrySet()) {
            String ou = "referentiels." + e.getKey();
            Map<String, Object> ref = objet(e.getValue(), ou);
            List<Object> valeurs = liste(ref.get("valeurs"), ou + ".valeurs");
            refs.put(e.getKey(), valeurs.stream().map(v -> {
                if (!(v instanceof String s)) throw new PolitiqueInvalideException(ou + " : valeur non textuelle " + v);
                return s;
            }).toList());
        }
        return refs;
    }

    private static RegleChargee lireRegle(Map<String, Object> r, int i, Map<String, List<String>> refs) {
        String ou = "regles[" + i + "]";
        String identifiant = texte(r, "identifiant", ou);
        ou = "règle " + identifiant;
        Object desc = r.get("description");
        String description = desc instanceof String s ? s : "";
        int score = entier(r, "score", ou);
        Niveau niveau = enumeration(Niveau.class, texte(r, "niveau", ou), ou + ".niveau");
        ActionRegle action = enumeration(ActionRegle.class, texte(r, "action", ou), ou + ".action");
        if (!(r.get("conjonction") instanceof Boolean conjonction)) {
            throw new PolitiqueInvalideException(ou + " : champ « conjonction » (true/false) manquant");
        }
        RegleChargee regle = new RegleChargee(identifiant, description, score, niveau, action, conjonction);

        List<Object> verifications = liste(r.get("verifications"), ou + ".verifications");
        if (verifications.isEmpty()) {
            throw new PolitiqueInvalideException(ou + " : aucune vérification");
        }
        for (int j = 0; j < verifications.size(); j++) {
            String ouV = ou + ".verifications[" + j + "]";
            Map<String, Object> v = objet(verifications.get(j), ouV);
            String methode = texte(v, "methode", ouV);
            String libelle = texte(v, "libelle", ouV);
            List<String> arguments = liste(v.getOrDefault("arguments", List.of()), ouV + ".arguments").stream()
                    .map(String::valueOf).toList();
            regle.ajouter(libelle, construire(methode, arguments, refs, ouV));
        }
        return regle;
    }

    /**
     * Associe chaque méthode du PSM à la vérification du runtime, comme le fait le code Java généré
     * ({@code ctx -> Verifications.methode(ctx, arguments...)}).
     */
    private static Predicate<ContexteUrl> construire(String methode, List<String> a,
                                                     Map<String, List<String>> refs, String ou) {
        return switch (methode) {
            case "imiteMarque" -> {
                attendreArguments(a, 2, methode, ou);
                List<String> domaines = referentiel(a.get(0), refs, ou);
                int distance = nombre(a.get(1), ou);
                yield ctx -> Verifications.imiteMarque(ctx, domaines, distance);
            }
            case "domaineRecent" -> {
                attendreArguments(a, 1, methode, ou);
                int jours = nombre(a.get(0), ou);
                yield ctx -> Verifications.domaineRecent(ctx, jours);
            }
            case "extensionParmi" -> {
                attendreArguments(a, 1, methode, ou);
                List<String> extensions = referentiel(a.get(0), refs, ou);
                yield ctx -> Verifications.extensionParmi(ctx, extensions);
            }
            case "urlContientMot" -> {
                attendreArguments(a, 1, methode, ou);
                List<String> mots = referentiel(a.get(0), refs, ou);
                yield ctx -> Verifications.urlContientMot(ctx, mots);
            }
            case "sansHttps" -> {
                attendreArguments(a, 0, methode, ou);
                yield Verifications::sansHttps;
            }
            case "hoteEstAdresseIP" -> {
                attendreArguments(a, 0, methode, ou);
                yield Verifications::hoteEstAdresseIP;
            }
            case "urlPlusLongueQue" -> {
                attendreArguments(a, 1, methode, ou);
                int max = nombre(a.get(0), ou);
                yield ctx -> Verifications.urlPlusLongueQue(ctx, max);
            }
            case "lienRaccourci" -> {
                attendreArguments(a, 0, methode, ou);
                yield Verifications::lienRaccourci;
            }
            case "presentDansListeNoire" -> {
                attendreArguments(a, 1, methode, ou);
                SourceListe source = source(a.get(0), ou);
                yield ctx -> Verifications.presentDansListeNoire(ctx, source);
            }
            default -> throw new PolitiqueInvalideException(ou + " : vérification inconnue « " + methode + " »");
        };
    }

    // ------------------------------------------------------------------ arguments

    private static void attendreArguments(List<String> a, int n, String methode, String ou) {
        if (a.size() != n) {
            throw new PolitiqueInvalideException(ou + " : " + methode + " attend " + n
                    + " argument(s), reçu " + a.size());
        }
    }

    private static List<String> referentiel(String arg, Map<String, List<String>> refs, String ou) {
        if (!arg.startsWith(PREFIXE_REFERENTIEL)) {
            throw new PolitiqueInvalideException(ou + " : référentiel attendu (Referentiels.NOM), reçu « " + arg + " »");
        }
        List<String> valeurs = refs.get(arg.substring(PREFIXE_REFERENTIEL.length()));
        if (valeurs == null) throw new PolitiqueInvalideException(ou + " : référentiel inconnu « " + arg + " »");
        return valeurs;
    }

    private static SourceListe source(String arg, String ou) {
        if (!arg.startsWith(PREFIXE_SOURCE)) {
            throw new PolitiqueInvalideException(ou + " : source attendue (SourceListe.NOM), reçu « " + arg + " »");
        }
        return enumeration(SourceListe.class, arg.substring(PREFIXE_SOURCE.length()), ou);
    }

    private static int nombre(String arg, String ou) {
        try {
            return Integer.parseInt(arg);
        } catch (NumberFormatException e) {
            throw new PolitiqueInvalideException(ou + " : entier attendu, reçu « " + arg + " »");
        }
    }

    // ------------------------------------------------------------------ accès typés au JSON

    @SuppressWarnings("unchecked")
    private static Map<String, Object> objet(Object o, String ou) {
        if (o instanceof Map<?, ?> m) return (Map<String, Object>) m;
        throw new PolitiqueInvalideException(ou + " : objet JSON attendu");
    }

    @SuppressWarnings("unchecked")
    private static List<Object> liste(Object o, String ou) {
        if (o instanceof List<?> l) return (List<Object>) l;
        throw new PolitiqueInvalideException(ou + " : tableau JSON attendu");
    }

    private static String texte(Map<String, Object> m, String champ, String ou) {
        if (m.get(champ) instanceof String s && !s.isBlank()) return s;
        throw new PolitiqueInvalideException(ou + " : champ texte « " + champ + " » manquant");
    }

    private static int entier(Map<String, Object> m, String champ, String ou) {
        if (m.get(champ) instanceof Long n && n >= Integer.MIN_VALUE && n <= Integer.MAX_VALUE) return n.intValue();
        throw new PolitiqueInvalideException(ou + " : champ entier « " + champ + " » manquant");
    }

    private static <E extends Enum<E>> E enumeration(Class<E> type, String valeur, String ou) {
        try {
            return Enum.valueOf(type, valeur);
        } catch (IllegalArgumentException e) {
            throw new PolitiqueInvalideException(ou + " : valeur « " + valeur + " » inconnue pour " + type.getSimpleName());
        }
    }

    // ------------------------------------------------------------------ moteur et règles construits

    private static final class MoteurCharge extends MoteurDetection {
        MoteurCharge(String politique, int seuilSuspect, int seuilDangereux) {
            super(politique, seuilSuspect, seuilDangereux);
        }

        void ajouter(RegleDetection r) {
            enregistrer(r);
        }
    }

    private static final class RegleChargee extends RegleDetection {
        RegleChargee(String identifiant, String description, int score,
                     Niveau niveau, ActionRegle action, boolean conjonction) {
            super(identifiant, description, score, niveau, action, conjonction);
        }

        void ajouter(String libelle, Predicate<ContexteUrl> test) {
            verifier(libelle, test);
        }
    }
}
