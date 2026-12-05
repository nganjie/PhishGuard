package cm.enspd.phishguard.app;

import cm.enspd.phishguard.runtime.Declenchement;
import cm.enspd.phishguard.runtime.MoteurDetection;
import cm.enspd.phishguard.runtime.ResultatAnalyse;

import java.nio.file.Path;
import java.util.List;

/** Démonstration en console : analyse un jeu d'URL de test. CODE ÉCRIT À LA MAIN. */
public final class Demo {

    public static void main(String[] args) throws Exception {
        MoteurDetection moteur = Plateforme.demarrer(Path.of("listes"), false);
        System.out.printf("Politique %s : %d règles, seuils %d / %d%n%n",
                moteur.politique(), moteur.regles().size(),
                moteur.seuilSuspect(), moteur.seuilDangereux());

        List<String> urls = args.length > 0 ? List.of(args) : List.of(
                "https://www.mtn.cm/momo",
                "https://mtn-momo-bonus.xyz/login",
                "https://0range-money.top/verify-pin",
                "https://afrilandfirstbnk.com/compte/update",
                "http://192.168.10.5/secure/login.php",
                "https://bit.ly/3xYzAbC",
                "http://phishing-test-enspd.com/pay",
                "https://orange-recettes-cuisine.com/jus",
                "https://www.google.com/search?q=enspd");

        for (String url : urls) {
            ResultatAnalyse r = moteur.analyser(url);
            System.out.printf("%-45s -> %-9s score %3d  %-11s (%.2f ms)%n",
                    url, r.verdict(), r.score(), r.decision(), r.dureeMs());
            for (Declenchement d : r.declenchements()) {
                System.out.printf("      + %-22s %3d  %s%n", d.regle(), d.score(), String.join(", ", d.raisons()));
            }
        }
    }
}
