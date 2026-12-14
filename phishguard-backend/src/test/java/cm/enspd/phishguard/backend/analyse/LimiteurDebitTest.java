package cm.enspd.phishguard.backend.analyse;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LimiteurDebitTest {

    @Test
    void refuseAuDelaDuMaximumPuisRepartALaMinuteSuivante() {
        LimiteurDebit l = new LimiteurDebit(3);
        for (int i = 0; i < 3; i++) assertTrue(l.autoriser("10.0.0.1", 100));
        assertFalse(l.autoriser("10.0.0.1", 100));
        assertTrue(l.autoriser("10.0.0.2", 100), "chaque adresse a son propre quota");
        assertTrue(l.autoriser("10.0.0.1", 101), "nouvelle fenêtre d'une minute");
    }

    @Test
    void nettoyerOublieLesFenetresTerminees() {
        LimiteurDebit l = new LimiteurDebit(1);
        assertTrue(l.autoriser("a", 5));
        assertFalse(l.autoriser("a", 5));
        l.nettoyer(6);
        assertTrue(l.autoriser("a", 5), "fenêtre oubliée : le compte repart de zéro");
    }
}
