package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ContexteUrl;
import cm.enspd.phishguard.runtime.MoteurDetection;

/**
 * Moteur de détection de la politique ProtectionCameroun (8 règles).
 * FICHIER GÉNÉRÉ PAR ACCELEO - seules les zones « user code » sont conservées.
 */
public class ProtectionCamerounMoteur extends MoteurDetection {

    public ProtectionCamerounMoteur() {
        super("ProtectionCameroun", 40, 70);
        enregistrer(new ImitationMobileMoneyRegle());
        enregistrer(new ImitationBanqueRegle());
        enregistrer(new DomaineTropRecentRegle());
        enregistrer(new ListeNoireConnueRegle());
        enregistrer(new ExtensionAbuseeRegle());
        enregistrer(new HoteAdresseIPRegle());
        enregistrer(new FormulaireNonChiffreRegle());
        enregistrer(new LienMasqueRegle());
        // Start of user code regles-manuelles
        // Ajoutez ici des règles écrites à la main, ex. : enregistrer(new MaRegle());
        // End of user code
    }

    @Override
    protected boolean estListeBlanche(ContexteUrl ctx) {
        // Start of user code liste-blanche
        return false;
        // End of user code
    }
}
