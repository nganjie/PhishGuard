package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.SourceListe;
import cm.enspd.phishguard.runtime.Verifications;

/**
 * Règle « ExtensionAbusee » : Extension souvent utilisee par les fraudeurs + mot sensible
 * Combinaison : toutes les vérifications (ET).
 * FICHIER GÉNÉRÉ PAR ACCELEO - NE PAS MODIFIER À LA MAIN.
 */
public class ExtensionAbuseeRegle extends RegleDetection {

    public ExtensionAbuseeRegle() {
        super("ExtensionAbusee", "Extension souvent utilisee par les fraudeurs + mot sensible", 45,
              Niveau.ELEVEE, ActionRegle.ALERTER, true);
        verifier("extension de domaine suspecte", ctx -> Verifications.extensionParmi(ctx, Referentiels.EXTENSIONS_EXTENSIONABUSEE_1));
        verifier("mot sensible dans l'URL (MotsSensibles)", ctx -> Verifications.urlContientMot(ctx, Referentiels.MOTS_MOTSSENSIBLES));
    }
}
