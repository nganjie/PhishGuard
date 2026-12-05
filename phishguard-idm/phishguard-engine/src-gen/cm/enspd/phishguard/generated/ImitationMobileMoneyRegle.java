package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.SourceListe;
import cm.enspd.phishguard.runtime.Verifications;

/**
 * Règle « ImitationMobileMoney » : Domaine non officiel qui imite MTN ou Orange
 * Combinaison : au moins une vérification (OU).
 * FICHIER GÉNÉRÉ PAR ACCELEO - NE PAS MODIFIER À LA MAIN.
 */
public class ImitationMobileMoneyRegle extends RegleDetection {

    public ImitationMobileMoneyRegle() {
        super("ImitationMobileMoney", "Domaine non officiel qui imite MTN ou Orange", 60,
              Niveau.CRITIQUE, ActionRegle.BLOQUER, false);
        verifier("imite la marque MTN", ctx -> Verifications.imiteMarque(ctx, Referentiels.DOMAINES_MTN, 2));
        verifier("imite la marque Orange", ctx -> Verifications.imiteMarque(ctx, Referentiels.DOMAINES_ORANGE, 2));
    }
}
