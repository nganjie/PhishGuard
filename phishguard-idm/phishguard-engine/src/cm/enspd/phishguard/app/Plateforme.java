package cm.enspd.phishguard.app;

import cm.enspd.phishguard.runtime.ChargeurPolitique;
import cm.enspd.phishguard.runtime.MoteurDetection;
import cm.enspd.phishguard.runtime.ServiceAgeDomaine;
import cm.enspd.phishguard.runtime.ServiceListesNoires;
import cm.enspd.phishguard.runtime.Verifications;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Assemble la plateforme : services + moteur.
 * Deux sources possibles pour le moteur, toutes deux produites par Acceleo depuis le même modèle :
 *  - le code Java GÉNÉRÉ, chargé par son nom de classe (défaut) ;
 *  - la politique JSON générée, si la propriété {@code phishguard.politique} donne son chemin.
 * CODE ÉCRIT À LA MAIN.
 */
public final class Plateforme {

    public static final String MOTEUR_PAR_DEFAUT =
            "cm.enspd.phishguard.generated.ProtectionCamerounMoteur";

    private Plateforme() { }

    public static MoteurDetection demarrer(Path dossierListes, boolean rdap) throws IOException {
        configurerServices(dossierListes, rdap);
        String politique = System.getProperty("phishguard.politique");
        if (politique != null && !politique.isBlank()) {
            return ChargeurPolitique.charger(Path.of(politique));
        }
        return moteurGenere();
    }

    /** Listes noires et âges de domaines utilisés par les vérifications. */
    public static void configurerServices(Path dossierListes, boolean rdap) throws IOException {
        ServiceListesNoires listes = new ServiceListesNoires().chargerDossier(dossierListes);
        ServiceAgeDomaine ages = new ServiceAgeDomaine(rdap)
                .chargerAgesConnus(dossierListes.resolve("ages-domaines.txt"));
        Verifications.configurer(ages, listes);
    }

    /** Moteur Java généré, choisi par {@code -Dphishguard.moteur=<classe>}. */
    public static MoteurDetection moteurGenere() {
        String classe = System.getProperty("phishguard.moteur", MOTEUR_PAR_DEFAUT);
        try {
            return (MoteurDetection) Class.forName(classe).getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Moteur généré introuvable : " + classe
                    + " (lancer le générateur Acceleo vers src-gen/)", e);
        }
    }
}
