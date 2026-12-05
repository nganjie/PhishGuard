package cm.enspd.phishguard.app;

import cm.enspd.phishguard.runtime.MoteurDetection;
import cm.enspd.phishguard.runtime.ServiceAgeDomaine;
import cm.enspd.phishguard.runtime.ServiceListesNoires;
import cm.enspd.phishguard.runtime.Verifications;

import java.io.IOException;
import java.nio.file.Path;

/**
 * Assemble la plateforme : services + moteur GÉNÉRÉ, chargé par son nom
 * (le code manuel ne dépend pas du nom de la politique).
 * CODE ÉCRIT À LA MAIN.
 */
public final class Plateforme {

    public static final String MOTEUR_PAR_DEFAUT =
            "cm.enspd.phishguard.generated.ProtectionCamerounMoteur";

    private Plateforme() { }

    public static MoteurDetection demarrer(Path dossierListes, boolean rdap) throws IOException {
        ServiceListesNoires listes = new ServiceListesNoires().chargerDossier(dossierListes);
        ServiceAgeDomaine ages = new ServiceAgeDomaine(rdap)
                .chargerAgesConnus(dossierListes.resolve("ages-domaines.txt"));
        Verifications.configurer(ages, listes);

        String classe = System.getProperty("phishguard.moteur", MOTEUR_PAR_DEFAUT);
        try {
            return (MoteurDetection) Class.forName(classe).getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Moteur généré introuvable : " + classe
                    + " (lancer le générateur Acceleo vers src-gen/)", e);
        }
    }
}
