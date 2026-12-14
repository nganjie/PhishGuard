package cm.enspd.phishguard.app;

import cm.enspd.phishguard.runtime.ChargeurPolitique;
import cm.enspd.phishguard.runtime.Declenchement;
import cm.enspd.phishguard.runtime.MoteurDetection;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.ResultatAnalyse;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Test de non-régression : le moteur Java généré et le moteur construit depuis la politique JSON
 * générée (même modèle moteur.xmi, deux gabarits Acceleo) doivent rendre exactement les mêmes verdicts.
 *
 * <pre>
 * java -cp bin cm.enspd.phishguard.app.TestParite [politique.json] [urls.txt]
 * </pre>
 * Code de sortie : 0 si tout est identique, 1 sinon. CODE ÉCRIT À LA MAIN.
 */
public final class TestParite {

    public static void main(String[] args) throws Exception {
        Path json = Path.of(args.length > 0 ? args[0] : "src-gen/politiques/ProtectionCameroun.json");
        Path urls = Path.of(args.length > 1 ? args[1] : "jeux/urls-reference.txt");

        Plateforme.configurerServices(Path.of("listes"), false);
        MoteurDetection java = Plateforme.moteurGenere();
        MoteurDetection depuisJson = ChargeurPolitique.charger(json);

        List<String> ecarts = new ArrayList<>();
        comparerStructure(java, depuisJson, ecarts);

        List<String> jeu = Files.readAllLines(urls, StandardCharsets.UTF_8).stream()
                .map(String::strip).filter(l -> !l.isEmpty() && !l.startsWith("#")).toList();
        Set<String> reglesDeclenchees = new TreeSet<>();
        for (String url : jeu) {
            ResultatAnalyse a = java.analyser(url);
            ResultatAnalyse b = depuisJson.analyser(url);
            a.declenchements().forEach(d -> reglesDeclenchees.add(d.regle()));
            String ra = resume(a);
            String rb = resume(b);
            boolean ok = ra.equals(rb);
            System.out.printf("%s %-60s %-9s %3d %s%n", ok ? "OK " : "KO ", tronquer(url), a.verdict(), a.score(), a.decision());
            if (!ok) ecarts.add(url + "\n      Java : " + ra + "\n      JSON : " + rb);
        }

        Set<String> jamais = new TreeSet<>();
        java.regles().forEach(r -> jamais.add(r.identifiant()));
        jamais.removeAll(reglesDeclenchees);

        System.out.printf("%n%d URL comparées, %d règles sur %d déclenchées au moins une fois.%n",
                jeu.size(), java.regles().size() - jamais.size(), java.regles().size());
        if (!jamais.isEmpty()) System.out.println("Règles jamais déclenchées par le jeu : " + jamais);

        if (ecarts.isEmpty()) {
            System.out.println("PARITÉ OK : verdicts Java == verdicts JSON.");
        } else {
            System.out.println("ÉCARTS (" + ecarts.size() + ") :");
            ecarts.forEach(e -> System.out.println("  - " + e));
            System.exit(1);
        }
    }

    private static void comparerStructure(MoteurDetection a, MoteurDetection b, List<String> ecarts) {
        if (!a.politique().equals(b.politique())) ecarts.add("nom de politique : " + a.politique() + " / " + b.politique());
        if (a.seuilSuspect() != b.seuilSuspect() || a.seuilDangereux() != b.seuilDangereux()) {
            ecarts.add("seuils : " + a.seuilSuspect() + "/" + a.seuilDangereux()
                    + " contre " + b.seuilSuspect() + "/" + b.seuilDangereux());
        }
        List<String> ra = a.regles().stream().map(TestParite::signature).toList();
        List<String> rb = b.regles().stream().map(TestParite::signature).toList();
        if (!ra.equals(rb)) ecarts.add("règles :\n      Java : " + ra + "\n      JSON : " + rb);
    }

    private static String signature(RegleDetection r) {
        return r.identifiant() + "(" + r.score() + "," + r.niveau() + "," + r.action() + ")";
    }

    /** Tout ce qui compte dans un résultat, sauf la durée. */
    private static String resume(ResultatAnalyse r) {
        StringBuilder sb = new StringBuilder()
                .append(r.verdict()).append(' ').append(r.score()).append(' ').append(r.decision());
        for (Declenchement d : r.declenchements()) {
            sb.append(" | ").append(d.regle()).append(' ').append(d.score()).append(' ')
              .append(d.niveau()).append(' ').append(d.action()).append(' ').append(d.raisons());
        }
        return sb.toString();
    }

    private static String tronquer(String url) {
        return url.length() <= 60 ? url : url.substring(0, 57) + "...";
    }
}
