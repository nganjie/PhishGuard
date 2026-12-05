package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.SourceListe;
import cm.enspd.phishguard.runtime.Verifications;

/**
 * Règle « DomaineTropRecent » : Domaine enregistre il y a moins de 30 jours
 * Combinaison : toutes les vérifications (ET).
 * FICHIER GÉNÉRÉ PAR ACCELEO - NE PAS MODIFIER À LA MAIN.
 */
public class DomaineTropRecentRegle extends RegleDetection {

    public DomaineTropRecentRegle() {
        super("DomaineTropRecent", "Domaine enregistre il y a moins de 30 jours", 25,
              Niveau.MOYENNE, ActionRegle.ALERTER, true);
        verifier("domaine cree il y a moins de 30 jours", ctx -> Verifications.domaineRecent(ctx, 30));
    }
}
