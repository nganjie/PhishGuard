package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.SourceListe;
import cm.enspd.phishguard.runtime.Verifications;

/**
 * Règle « ImitationBanque » : Domaine non officiel qui imite une banque locale
 * Combinaison : toutes les vérifications (ET).
 * FICHIER GÉNÉRÉ PAR ACCELEO - NE PAS MODIFIER À LA MAIN.
 */
public class ImitationBanqueRegle extends RegleDetection {

    public ImitationBanqueRegle() {
        super("ImitationBanque", "Domaine non officiel qui imite une banque locale", 60,
              Niveau.CRITIQUE, ActionRegle.BLOQUER, true);
        verifier("imite la marque Afriland", ctx -> Verifications.imiteMarque(ctx, Referentiels.DOMAINES_AFRILAND, 2));
    }
}
