package cm.enspd.phishguard.generated;

import cm.enspd.phishguard.runtime.ActionRegle;
import cm.enspd.phishguard.runtime.Niveau;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.runtime.SourceListe;
import cm.enspd.phishguard.runtime.Verifications;

/**
 * Règle « HoteAdresseIP » : Le lien pointe vers une adresse IP au lieu d'un nom de domaine
 * Combinaison : toutes les vérifications (ET).
 * FICHIER GÉNÉRÉ PAR ACCELEO - NE PAS MODIFIER À LA MAIN.
 */
public class HoteAdresseIPRegle extends RegleDetection {

    public HoteAdresseIPRegle() {
        super("HoteAdresseIP", "Le lien pointe vers une adresse IP au lieu d'un nom de domaine", 35,
              Niveau.MOYENNE, ActionRegle.ALERTER, true);
        verifier("adresse IP a la place d'un nom de domaine", ctx -> Verifications.hoteEstAdresseIP(ctx));
    }
}
