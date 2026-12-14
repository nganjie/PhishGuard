package cm.enspd.phishguard.verification;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VerificateurDslTest {

    private static String politique;

    @BeforeAll
    static void charger() throws IOException {
        politique = Files.readString(Path.of("../exemples/politique-cameroun.phg"));
    }

    private static RapportVerification fragment(String texte) {
        return VerificateurDsl.verifier(texte, politique);
    }

    private static Diagnostic premiere(RapportVerification r) {
        assertFalse(r.valide(), "une erreur était attendue");
        return r.erreurs().get(0);
    }

    @Test
    void laPolitiqueDExempleEstValide() {
        RapportVerification r = VerificateurDsl.verifier(politique, null);
        assertTrue(r.valide(), () -> r.diagnostics().toString());
        assertEquals(List.of(), r.diagnostics());
        assertEquals(8, r.regles().size());
    }

    @Test
    void fragmentValideUtilisantLesReferentielsDeLaPolitiqueActive() {
        RapportVerification r = fragment("""
                // Nouvelle arnaque : faux paiement urgent
                regle PaiementUrgent {
                    description "Paiement urgent sur un domaine jetable"
                    si toutes {
                        url_contient MotsSensibles
                        extension_parmi [".xyz", ".top"]
                        sans_https
                    }
                    alors score 50 niveau elevee action alerter
                }
                """);
        assertTrue(r.valide(), () -> r.diagnostics().toString());
        assertEquals(List.of("PaiementUrgent"), r.regles());
    }

    @Test
    void fragmentAvecSesPropresReferentiels() {
        RapportVerification r = fragment("""
                marque CAMTEL "Camtel" domaines "camtel.cm"
                mots MotsColis = ["colis", "livraison", "douane"]
                regle FauxCamtel {
                    si au_moins_une { imite CAMTEL distance 1  url_contient MotsColis }
                    alors score 70 niveau critique action bloquer
                }
                """);
        assertTrue(r.valide(), () -> r.diagnostics().toString());
    }

    @Test
    void erreurDeSyntaxeAvecLigneEtColonne() {
        Diagnostic d = premiere(fragment("""
                regle Test {
                    si toutes {
                        sans_https
                    }
                    alors score 50 niveau haute action alerter
                }
                """));
        assertEquals(5, d.ligne());
        assertEquals(27, d.colonne());
        assertTrue(d.message().contains("faible, moyenne, elevee, critique"), d.message());
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource(delimiter = '|', value = {
            "score hors bornes      | alors score 150 niveau elevee action alerter | scoreValide",
            "blocage niveau faible  | alors score 50 niveau faible action bloquer  | blocageReserveAuxMenacesGraves",
    })
    void contraintesOclDUneRegle(String cas, String alors, String contrainte) {
        Diagnostic d = premiere(fragment("regle R {\n si toutes { hote_ip }\n " + alors + "\n}"));
        assertEquals(3, d.ligne());
        assertTrue(d.message().contains(contrainte), d.message());
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource(delimiter = '|', value = {
            "distance           | imite MTN distance 5               | distanceRaisonnable",
            "jours              | domaine_recent 0 jours             | joursPositifs",
            "extension          | extension_parmi [\"xyz\"]          | extensionsCommencentParPoint",
            "longueur           | url_longueur > 10                  | longueurPlausible",
            "marque inconnue    | imite Wave                         | Marque inconnue « Wave »",
            "liste inconnue     | url_contient MotsInconnus          | Liste de mots inconnue",
            "condition inconnue | executer_commande                  | Condition inconnue",
    })
    void contraintesDesConditions(String cas, String condition, String attendu) {
        Diagnostic d = premiere(fragment("regle R {\n si toutes {\n  " + condition + "\n }\n alors score 10 niveau faible action journaliser\n}"));
        assertEquals(3, d.ligne(), d::toString);
        assertTrue(d.message().contains(attendu), d.message());
    }

    @Test
    void contraintesDesReferentiels() {
        RapportVerification r = fragment("""
                marque Wave domaines "Wave.com", "wave"
                mots M = ["ok", "valide"]
                regle R { si toutes { imite Wave url_contient M } alors score 10 niveau faible action journaliser }
                """);
        List<String> messages = r.erreurs().stream().map(Diagnostic::message).toList();
        assertEquals(3, messages.size(), messages::toString);
        assertTrue(messages.get(0).contains("domainesValides") && messages.get(0).contains("Wave.com"));
        assertTrue(messages.get(1).contains("domainesValides") && messages.get(1).contains("« wave »"));
        assertTrue(messages.get(2).contains("motsNonVides"));
    }

    @Test
    void nomsUniquesEtReglesExistantes() {
        RapportVerification r = fragment("""
                marque MTN domaines "mtn.cm"
                regle HoteAdresseIP { si toutes { hote_ip } alors score 40 niveau moyenne action alerter }
                regle A { si toutes { hote_ip } alors score 10 niveau faible action journaliser }
                regle A { si toutes { sans_https } alors score 10 niveau faible action journaliser }
                """);
        List<Diagnostic> d = r.diagnostics();
        assertTrue(d.stream().anyMatch(x -> x.ligne() == 1 && x.message().contains("nomsMarquesUniques")), d::toString);
        assertTrue(d.stream().anyMatch(x -> x.ligne() == 2 && x.gravite() == Diagnostic.Gravite.AVERTISSEMENT
                && x.message().contains("remplacera")), d::toString);
        assertTrue(d.stream().anyMatch(x -> x.ligne() == 4 && x.message().contains("nomsReglesUniques")), d::toString);
    }

    @Test
    void seuilsIncoherentsDansUnePolitique() {
        String texte = politique.replace("seuils suspect 40 dangereux 70", "seuils suspect 80 dangereux 70");
        Diagnostic d = premiere(VerificateurDsl.verifier(texte, null));
        assertTrue(d.message().contains("seuilsCoherents"), d.message());
    }

    @Test
    void motCleCommeNomEtCaracteresInvalides() {
        assertTrue(premiere(fragment("regle score { si toutes { hote_ip } alors score 10 niveau faible action journaliser }"))
                .message().contains("mot-clé"));
        assertTrue(fragment("regle ^score { si toutes { hote_ip } alors score 10 niveau faible action journaliser }").valide());
        Diagnostic d = premiere(fragment("regle R { si toutes { hote_ip } alors score 10 niveau faible action journaliser } ;"));
        assertTrue(d.message().contains("Caractère inattendu « ; »"), d.message());
    }

    @Test
    void texteVideOuIncomplet() {
        assertTrue(premiere(fragment("   // rien\n")).message().contains("au moins une règle"));
        Diagnostic d = premiere(fragment("regle R {\n si toutes { hote_ip }\n alors score 10 niveau faible action journaliser\n"));
        assertEquals(4, d.ligne());
        assertTrue(d.message().contains("la fin du texte"), d.message());
        assertTrue(premiere(fragment("regle R { description \"oups }")).message().contains("non terminée"));
    }

    @Test
    void plusieursErreursSignaleesApresReprise() {
        RapportVerification r = fragment("""
                regle A { si toutes { } alors score 10 niveau faible action journaliser }
                regle B { si toutes { hote_ip } alors score 0 niveau faible action journaliser }
                regle C { si chacune { hote_ip } alors score 10 niveau faible action journaliser }
                """);
        assertEquals(List.of(1, 2, 3), r.erreurs().stream().map(Diagnostic::ligne).toList(), r.diagnostics()::toString);
    }
}
