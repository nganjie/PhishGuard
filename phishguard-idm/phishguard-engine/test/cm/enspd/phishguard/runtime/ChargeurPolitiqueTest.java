package cm.enspd.phishguard.runtime;

import cm.enspd.phishguard.app.Plateforme;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Non-régression des deux générateurs Acceleo (cahier des charges, section 3.10) :
 * moteur Java généré et moteur construit depuis la politique JSON générée -> mêmes verdicts.
 */
class ChargeurPolitiqueTest {

    private static final Path POLITIQUE = Path.of("src-gen/politiques/ProtectionCameroun.json");

    private static MoteurDetection moteurJava;
    private static MoteurDetection moteurJson;
    private static String json;

    @BeforeAll
    static void preparer() throws IOException {
        Plateforme.configurerServices(Path.of("listes"), false);
        moteurJava = Plateforme.moteurGenere();
        json = Files.readString(POLITIQUE, StandardCharsets.UTF_8);
        moteurJson = ChargeurPolitique.depuisTexte(json);
    }

    static List<String> urlsReference() throws IOException {
        return Files.readAllLines(Path.of("jeux/urls-reference.txt"), StandardCharsets.UTF_8).stream()
                .map(String::strip).filter(l -> !l.isEmpty() && !l.startsWith("#")).toList();
    }

    @Test
    void memeStructure() {
        assertEquals(moteurJava.politique(), moteurJson.politique());
        assertEquals(moteurJava.seuilSuspect(), moteurJson.seuilSuspect());
        assertEquals(moteurJava.seuilDangereux(), moteurJson.seuilDangereux());
        assertEquals(signatures(moteurJava), signatures(moteurJson));
    }

    @ParameterizedTest
    @MethodSource("urlsReference")
    void memeVerdict(String url) {
        assertEquals(resume(moteurJava.analyser(url)), resume(moteurJson.analyser(url)), url);
    }

    @Test
    void chaqueRegleEstCouverteParLeJeu() throws IOException {
        var declenchees = urlsReference().stream()
                .flatMap(u -> moteurJava.analyser(u).declenchements().stream())
                .map(Declenchement::regle).collect(Collectors.toSet());
        moteurJava.regles().forEach(r -> assertTrue(declenchees.contains(r.identifiant()), r.identifiant()));
    }

    @Test
    void refuseUnReferentielInconnu() {
        String casse = json.replace("\"Referentiels.DOMAINES_MTN\"", "\"Referentiels.INCONNU\"");
        var e = assertThrows(PolitiqueInvalideException.class, () -> ChargeurPolitique.depuisTexte(casse));
        assertTrue(e.getMessage().contains("référentiel inconnu"), e.getMessage());
    }

    @Test
    void refuseUneVerificationInconnue() {
        String casse = json.replaceFirst("\"sansHttps\"", "\"executerCommande\"");
        assertThrows(PolitiqueInvalideException.class, () -> ChargeurPolitique.depuisTexte(casse));
    }

    @Test
    void refuseDesSeuilsIncoherents() {
        String casse = json.replaceFirst("\"seuilSuspect\"\\s*:\\s*40", "\"seuilSuspect\": 80");
        assertThrows(PolitiqueInvalideException.class, () -> ChargeurPolitique.depuisTexte(casse));
    }

    @Test
    void refuseUnFormatInconnuOuUnJsonCasse() {
        assertThrows(PolitiqueInvalideException.class,
                () -> ChargeurPolitique.depuisTexte(json.replace("phishguard-politique/1", "autre/9")));
        assertThrows(PolitiqueInvalideException.class, () -> ChargeurPolitique.depuisTexte("{\"format\": "));
    }

    private static List<String> signatures(MoteurDetection m) {
        return m.regles().stream().map(r -> r.identifiant() + "/" + r.score() + "/" + r.niveau() + "/" + r.action()).toList();
    }

    private static String resume(ResultatAnalyse r) {
        return r.verdict() + " " + r.score() + " " + r.decision() + " " + r.declenchements().stream()
                .map(d -> d.regle() + d.raisons()).toList();
    }
}
