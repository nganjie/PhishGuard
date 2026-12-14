package cm.enspd.phishguard.backend.politique;

import cm.enspd.phishguard.generated.ProtectionCamerounMoteur;
import cm.enspd.phishguard.runtime.MoteurDetection;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MoteurActifTest {

    @Test
    void echoueTantQueRienNEstCharge() {
        assertThrows(IllegalStateException.class, () -> new MoteurActif().etat());
    }

    @Test
    void remplacementAtomiqueEtEtatPrecedentRenvoye() {
        MoteurActif actif = new MoteurActif();
        MoteurDetection v1 = new ProtectionCamerounMoteur();
        MoteurDetection v2 = new ProtectionCamerounMoteur();
        assertNull(actif.remplacer(v1, UUID.randomUUID(), 1));
        MoteurActif.Etat avant = actif.etat();
        assertSame(avant, actif.remplacer(v2, UUID.randomUUID(), 2));
        assertSame(v2, actif.etat().moteur());
        assertEquals(2, actif.etat().numero());
        assertSame(v1, avant.moteur(), "une analyse en cours garde l'état qu'elle a lu");
    }
}
