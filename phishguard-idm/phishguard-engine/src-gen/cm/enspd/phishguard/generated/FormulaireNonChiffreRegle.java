package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.SourceListe;
import cm.enspd.phishguard.runtime.Verifications;

/**
 * Règle « FormulaireNonChiffre » : Page sensible servie sans HTTPS
 * Combinaison : toutes les vérifications (ET).
 * FICHIER GÉNÉRÉ PAR ACCELEO - NE PAS MODIFIER À LA MAIN.
 */
public class FormulaireNonChiffreRegle extends RegleDetection {

    public FormulaireNonChiffreRegle() {
        super("FormulaireNonChiffre", "Page sensible servie sans HTTPS", 30,
              Niveau.MOYENNE, ActionRegle.ALERTER, true);
        verifier("connexion non chiffree (pas de HTTPS)", ctx -> Verifications.sansHttps(ctx));
        verifier("mot sensible dans l'URL (MotsSensibles)", ctx -> Verifications.urlContientMot(ctx, Referentiels.MOTS_MOTSSENSIBLES));
    }
}
