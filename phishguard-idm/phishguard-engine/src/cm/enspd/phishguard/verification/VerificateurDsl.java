package cm.enspd.phishguard.verification;

import cm.enspd.phishguard.verification.Diagnostic.Gravite;
import cm.enspd.phishguard.verification.Lexeur.Jeton;
import cm.enspd.phishguard.verification.Lexeur.Type;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Vérifie un texte PhishGuard DSL sans Eclipse : syntaxe de PhishGuardDsl.xtext, résolution des références
 * (imite, url_contient) et les 11 contraintes OCL de phishguard.ecore. Utilisé par l'éditeur web pour signaler
 * les erreurs avant la soumission d'une proposition (F-15). La validation de référence reste celle de la chaîne
 * IDM dans Eclipse (Xtext + OCL) au moment de la génération.
 * <p>
 * Deux formes de texte : une politique complète ({@code politique Nom { ... }}) ou un fragment proposé par un
 * analyste (déclarations {@code marque} / {@code mots} puis une ou plusieurs {@code regle}) dont les références se
 * résolvent aussi dans la politique de référence (la politique active).
 * CODE ÉCRIT À LA MAIN.
 */
public final class VerificateurDsl {

    private static final int ERREURS_MAX = 50;

    private VerificateurDsl() { }

    /** Politique complète si le texte commence par « politique », fragment de règles sinon. */
    public static RapportVerification verifier(String texte, String politiqueDeReference) {
        Analyse a = new Analyse(texte == null ? "" : texte);
        Contexte ctx = politiqueDeReference == null ? Contexte.VIDE : Contexte.de(politiqueDeReference);
        if (a.courant().est("politique")) {
            a.politique();
        } else {
            a.fragment(ctx);
        }
        a.verifierReferences(ctx);
        return a.rapport();
    }

    /** Noms déclarés dans une politique (marques, listes de mots, règles), même si elle contient des erreurs. */
    private record Contexte(Set<String> marques, Set<String> listes, Set<String> regles) {
        static final Contexte VIDE = new Contexte(Set.of(), Set.of(), Set.of());

        static Contexte de(String politique) {
            Analyse a = new Analyse(politique);
            if (a.courant().est("politique")) a.politique();
            else a.fragment(VIDE);
            return new Contexte(a.marques.keySet(), a.listes.keySet(), a.regles.keySet());
        }
    }

    private static final class ErreurSyntaxe extends RuntimeException {
        private static final long serialVersionUID = 1L;
        final transient Jeton jeton;

        ErreurSyntaxe(Jeton jeton, String message) {
            super(message, null, false, false);
            this.jeton = jeton;
        }
    }

    private static final class Analyse {
        private final List<Diagnostic> diagnostics = new ArrayList<>();
        private final List<Jeton> jetons;
        private int i;

        final Map<String, Jeton> marques = new LinkedHashMap<>();
        final Map<String, Jeton> listes = new LinkedHashMap<>();
        final Map<String, Jeton> regles = new LinkedHashMap<>();
        private final List<Jeton> refsMarques = new ArrayList<>();
        private final List<Jeton> refsListes = new ArrayList<>();

        Analyse(String texte) {
            this.jetons = new Lexeur(texte, diagnostics).jetons();
        }

        Jeton courant() {
            return jetons.get(i);
        }

        // ------------------------------------------------------------ structure

        void politique() {
            try {
                attendre("politique");
                identifiant("le nom de la politique");
                attendre("{");
                attendre("seuils");
                attendre("suspect");
                Jeton js = entier("le seuil suspect");
                attendre("dangereux");
                Jeton jd = entier("le seuil dangereux");
                int s = (Integer) js.valeur();
                int d = (Integer) jd.valeur();
                if (!(s > 0 && s < d && d <= 100)) {
                    erreur(js, "Contrainte seuilsCoherents : il faut 0 < suspect < dangereux <= 100 (ici " + s + " et " + d + ")");
                }
            } catch (ErreurSyntaxe e) {
                signaler(e);
                synchroniser();
            }
            elements(true);
            if (courant().est("}")) {
                i++;
                if (courant().type() != Type.FIN) erreur(courant(), "Texte inattendu après la fin de la politique : " + courant().decrire());
            } else if (!aDesErreurs()) {
                erreur(courant(), "Attendu « } » pour fermer la politique, trouvé " + courant().decrire());
            }
        }

        void fragment(Contexte ctx) {
            if (courant().type() == Type.FIN) {
                erreur(courant(), "Texte vide : une proposition contient au moins une règle (regle Nom { ... })");
                return;
            }
            elements(false);
            if (courant().type() != Type.FIN && !aDesErreurs()) {
                erreur(courant(), "Attendu « regle », « marque » ou « mots », trouvé " + courant().decrire());
            }
            for (Map.Entry<String, Jeton> m : marques.entrySet()) {
                if (ctx.marques().contains(m.getKey())) {
                    erreur(m.getValue(), "Contrainte nomsMarquesUniques : la marque « " + m.getKey()
                            + " » existe déjà dans la politique active ; utilisez-la directement");
                }
            }
            for (Map.Entry<String, Jeton> r : regles.entrySet()) {
                if (ctx.regles().contains(r.getKey())) {
                    avertissement(r.getValue(), "La règle « " + r.getKey()
                            + " » existe déjà dans la politique active : la proposition la remplacera");
                }
            }
        }

        /** (marque | mots)* regle+ , jusqu'à « } » (politique) ou la fin du texte (fragment). */
        private void elements(boolean dansPolitique) {
            boolean regleVue = false;
            while (courant().type() != Type.FIN && !(dansPolitique && courant().est("}"))) {
                if (diagnostics.size() >= ERREURS_MAX) return;
                Jeton j = courant();
                try {
                    if (j.est("regle")) {
                        regle();
                        regleVue = true;
                    } else if (j.est("marque") || j.est("mots")) {
                        if (regleVue) {
                            erreur(j, "Les déclarations « marque » et « mots » doivent précéder les règles");
                        }
                        if (j.est("marque")) marque();
                        else listeMots();
                    } else {
                        throw new ErreurSyntaxe(j, "Attendu « regle », « marque » ou « mots », trouvé " + j.decrire());
                    }
                } catch (ErreurSyntaxe e) {
                    signaler(e);
                    synchroniser();
                }
            }
            if (!regleVue && !aDesErreurs()) {
                erreur(courant(), "Au moins une règle est attendue (regle Nom { ... })");
            }
        }

        /** Après une erreur : reprendre à la prochaine déclaration. */
        private void synchroniser() {
            if (courant().type() != Type.FIN) i++;
            while (courant().type() != Type.FIN
                    && !courant().est("regle") && !courant().est("marque") && !courant().est("mots")) {
                i++;
            }
        }

        // ------------------------------------------------------------ référentiels

        private void marque() {
            attendre("marque");
            Jeton nom = identifiant("le nom de la marque");
            declarer(marques, nom, "marque");
            if (courant().type() == Type.STRING) i++;
            attendre("domaines");
            do {
                Jeton d = chaine("un domaine officiel");
                String v = (String) d.valeur();
                if (!(v.indexOf('.') >= 1 && v.indexOf(' ') < 0 && v.equals(v.toLowerCase()))) {
                    erreur(d, "Contrainte domainesValides : « " + v
                            + " » doit être un domaine en minuscules, sans espace, avec un point après le premier caractère");
                }
            } while (virgule());
        }

        private void listeMots() {
            attendre("mots");
            Jeton nom = identifiant("le nom de la liste de mots");
            declarer(listes, nom, "liste de mots");
            attendre("=");
            attendre("[");
            do {
                Jeton m = chaine("un mot");
                if (((String) m.valeur()).length() < 3) {
                    erreur(m, "Contrainte motsNonVides : chaque mot fait au moins 3 caractères (" + m.texte() + ")");
                }
            } while (virgule());
            attendre("]");
        }

        // ------------------------------------------------------------ règles

        private void regle() {
            attendre("regle");
            Jeton nom = identifiant("le nom de la règle");
            declarer(regles, nom, "règle");
            if (courant().est("desactivee")) i++;
            attendre("{");
            if (courant().est("description")) {
                i++;
                chaine("la description");
            }
            attendre("si");
            Jeton op = courant();
            if (!op.est("toutes") && !op.est("au_moins_une")) {
                throw new ErreurSyntaxe(op, "Attendu « toutes » ou « au_moins_une » après « si », trouvé " + op.decrire());
            }
            i++;
            attendre("{");
            int conditions = 0;
            while (!courant().est("}") && courant().type() != Type.FIN) {
                condition();
                conditions++;
            }
            if (conditions == 0) {
                throw new ErreurSyntaxe(courant(), "Au moins une condition est attendue dans « si … { } »");
            }
            attendre("}");
            attendre("alors");
            attendre("score");
            Jeton score = entier("le score");
            attendre("niveau");
            Jeton niveau = parmi("le niveau", "faible", "moyenne", "elevee", "critique");
            attendre("action");
            Jeton action = parmi("l'action", "journaliser", "alerter", "bloquer");
            attendre("}");

            int s = (Integer) score.valeur();
            if (s < 1 || s > 100) {
                erreur(score, "Contrainte scoreValide : le score est compris entre 1 et 100 (ici " + s + ")");
            }
            if (action.est("bloquer") && !(niveau.est("elevee") || niveau.est("critique"))) {
                erreur(action, "Contrainte blocageReserveAuxMenacesGraves : « bloquer » exige le niveau elevee ou critique");
            }
        }

        private void condition() {
            Jeton j = courant();
            if (j.est("imite")) {
                i++;
                refsMarques.add(identifiant("le nom d'une marque"));
                if (courant().est("distance")) {
                    i++;
                    Jeton d = entier("la distance");
                    int v = (Integer) d.valeur();
                    if (v < 1 || v > 3) erreur(d, "Contrainte distanceRaisonnable : la distance est comprise entre 1 et 3 (ici " + v + ")");
                }
            } else if (j.est("domaine_recent")) {
                i++;
                Jeton n = entier("un nombre de jours");
                int v = (Integer) n.valeur();
                if (v <= 0 || v > 365) erreur(n, "Contrainte joursPositifs : entre 1 et 365 jours (ici " + v + ")");
                attendre("jours");
            } else if (j.est("extension_parmi")) {
                i++;
                attendre("[");
                do {
                    Jeton e = chaine("une extension");
                    String v = (String) e.valeur();
                    if (!(v.startsWith(".") && v.length() >= 2)) {
                        erreur(e, "Contrainte extensionsCommencentParPoint : « " + v + " » doit commencer par un point (ex. \".xyz\")");
                    }
                } while (virgule());
                attendre("]");
            } else if (j.est("url_contient")) {
                i++;
                refsListes.add(identifiant("le nom d'une liste de mots"));
            } else if (j.est("sans_https") || j.est("hote_ip") || j.est("lien_raccourci")) {
                i++;
            } else if (j.est("url_longueur")) {
                i++;
                attendre(">");
                Jeton n = entier("une longueur");
                int v = (Integer) n.valeur();
                if (v < 30) erreur(n, "Contrainte longueurPlausible : la longueur est d'au moins 30 caractères (ici " + v + ")");
            } else if (j.est("liste_noire")) {
                i++;
                parmi("la source de la liste noire", "phishtank", "openphish", "urlhaus", "interne");
            } else {
                throw new ErreurSyntaxe(j, "Condition inconnue " + j.decrire() + " ; attendu : imite, domaine_recent, "
                        + "extension_parmi, url_contient, sans_https, hote_ip, url_longueur, lien_raccourci ou liste_noire");
            }
        }

        // ------------------------------------------------------------ références

        void verifierReferences(Contexte ctx) {
            for (Jeton r : refsMarques) {
                if (!marques.containsKey(r.texte()) && !ctx.marques().contains(r.texte())) {
                    erreur(r, "Marque inconnue « " + r.texte() + " »" + connus(marques.keySet(), ctx.marques()));
                }
            }
            for (Jeton r : refsListes) {
                if (!listes.containsKey(r.texte()) && !ctx.listes().contains(r.texte())) {
                    erreur(r, "Liste de mots inconnue « " + r.texte() + " »" + connus(listes.keySet(), ctx.listes()));
                }
            }
        }

        private static String connus(Set<String> locaux, Set<String> contexte) {
            Set<String> tous = new LinkedHashSet<>(locaux);
            tous.addAll(contexte);
            return tous.isEmpty() ? "" : " (disponibles : " + String.join(", ", tous) + ")";
        }

        // ------------------------------------------------------------ outils

        private void attendre(String attendu) {
            Jeton j = courant();
            if (!j.est(attendu)) throw new ErreurSyntaxe(j, "Attendu « " + attendu + " », trouvé " + j.decrire());
            i++;
        }

        private Jeton identifiant(String role) {
            Jeton j = courant();
            if (j.type() == Type.ID) {
                i++;
                return j;
            }
            if (j.type() == Type.MOT_CLE) {
                throw new ErreurSyntaxe(j, "« " + j.texte() + " » est un mot-clé du langage : il ne peut pas servir de nom (" + role
                        + ") ; écrire ^" + j.texte() + " ou choisir un autre nom");
            }
            throw new ErreurSyntaxe(j, "Attendu " + role + ", trouvé " + j.decrire());
        }

        private Jeton entier(String role) {
            Jeton j = courant();
            if (j.type() != Type.INT) throw new ErreurSyntaxe(j, "Attendu un nombre entier (" + role + "), trouvé " + j.decrire());
            i++;
            return j;
        }

        private Jeton chaine(String role) {
            Jeton j = courant();
            if (j.type() != Type.STRING) throw new ErreurSyntaxe(j, "Attendu une chaîne entre guillemets (" + role + "), trouvé " + j.decrire());
            i++;
            return j;
        }

        private Jeton parmi(String role, String... valeurs) {
            Jeton j = courant();
            for (String v : valeurs) {
                if (j.est(v)) {
                    i++;
                    return j;
                }
            }
            throw new ErreurSyntaxe(j, "Valeur incorrecte pour " + role + " : " + j.decrire() + " ; attendu : " + String.join(", ", valeurs));
        }

        private boolean virgule() {
            if (courant().est(",")) {
                i++;
                return true;
            }
            return false;
        }

        private void declarer(Map<String, Jeton> table, Jeton nom, String genre) {
            if (table.containsKey(nom.texte())) {
                String contrainte = switch (genre) {
                    case "règle" -> "Contrainte nomsReglesUniques : ";
                    case "marque" -> "Contrainte nomsMarquesUniques : ";
                    default -> "";
                };
                erreur(nom, contrainte + genre + " « " + nom.texte() + " » déjà déclarée");
            } else {
                table.put(nom.texte(), nom);
            }
        }

        private void signaler(ErreurSyntaxe e) {
            erreur(e.jeton, e.getMessage());
        }

        private void erreur(Jeton j, String message) {
            diagnostics.add(new Diagnostic(Gravite.ERREUR, j.ligne(), j.colonne(), message));
        }

        private void avertissement(Jeton j, String message) {
            diagnostics.add(new Diagnostic(Gravite.AVERTISSEMENT, j.ligne(), j.colonne(), message));
        }

        private boolean aDesErreurs() {
            return diagnostics.stream().anyMatch(d -> d.gravite() == Gravite.ERREUR);
        }

        RapportVerification rapport() {
            List<Diagnostic> tries = new ArrayList<>(diagnostics);
            tries.sort((a, b) -> a.ligne() != b.ligne() ? Integer.compare(a.ligne(), b.ligne()) : Integer.compare(a.colonne(), b.colonne()));
            return new RapportVerification(!aDesErreurs(), List.copyOf(tries), List.copyOf(regles.keySet()));
        }
    }
}
