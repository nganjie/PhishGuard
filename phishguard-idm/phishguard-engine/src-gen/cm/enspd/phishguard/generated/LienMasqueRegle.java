package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.SourceListe;
import cm.enspd.phishguard.runtime.Verifications;

/**
 * Règle « LienMasque » : Lien raccourci ou URL anormalement longue
 * Combinaison : au moins une vérification (OU).
 * FICHIER GÉNÉRÉ PAR ACCELEO - NE PAS MODIFIER À LA MAIN.
 */
public class LienMasqueRegle extends RegleDetection {

    public LienMasqueRegle() {
        super("LienMasque", "Lien raccourci ou URL anormalement longue", 15,
              Niveau.FAIBLE, ActionRegle.JOURNALISER, false);
        verifier("lien raccourci qui masque la destination", ctx -> Verifications.lienRaccourci(ctx));
        verifier("URL de plus de 120 caracteres", ctx -> Verifications.urlPlusLongueQue(ctx, 120));
    }
}
