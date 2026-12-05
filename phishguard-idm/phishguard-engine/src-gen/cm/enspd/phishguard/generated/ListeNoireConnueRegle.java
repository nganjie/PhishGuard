package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.SourceListe;
import cm.enspd.phishguard.runtime.Verifications;

/**
 * Règle « ListeNoireConnue » : URL deja signalee dans une liste publique de phishing
 * Combinaison : au moins une vérification (OU).
 * FICHIER GÉNÉRÉ PAR ACCELEO - NE PAS MODIFIER À LA MAIN.
 */
public class ListeNoireConnueRegle extends RegleDetection {

    public ListeNoireConnueRegle() {
        super("ListeNoireConnue", "URL deja signalee dans une liste publique de phishing", 100,
              Niveau.CRITIQUE, ActionRegle.BLOQUER, false);
        verifier("present dans la liste noire PHISHTANK", ctx -> Verifications.presentDansListeNoire(ctx, SourceListe.PHISHTANK));
        verifier("present dans la liste noire OPENPHISH", ctx -> Verifications.presentDansListeNoire(ctx, SourceListe.OPENPHISH));
        verifier("present dans la liste noire INTERNE", ctx -> Verifications.presentDansListeNoire(ctx, SourceListe.INTERNE));
    }
}
