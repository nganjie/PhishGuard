package cm.enspd.phishguard.evaluation;

import cm.enspd.phishguard.app.Plateforme;
import cm.enspd.phishguard.evaluation.EvaluateurPolitique.Classement;
import cm.enspd.phishguard.evaluation.EvaluateurPolitique.Rapport;
import cm.enspd.phishguard.runtime.ChargeurPolitique;
import cm.enspd.phishguard.runtime.MoteurDetection;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EvaluateurPolitiqueTest {

    private static MoteurDetection moteur;

    @BeforeAll
    static void preparer() throws Exception {
        Plateforme.configurerServices(Path.of("listes"), false);
        moteur = ChargeurPolitique.charger(Path.of("src-gen/politiques/ProtectionCameroun.json"));
    }

    @Test
    void lectureDuJeuEtiquete() {
        List<JeuReference.Cas> cas = JeuReference.lire("""
                # commentaire
                PHISHING https://faux.xyz/login

                legitime   https://www.mtn.cm/
                """);
        assertEquals(2, cas.size());
        assertEquals(JeuReference.Attendu.LEGITIME, cas.get(1).attendu());
        assertEquals("https://www.mtn.cm/", cas.get(1).url());
        assertEquals(4, cas.get(1).ligne());
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> JeuReference.lire("\nDOUTEUX https://x.cm"));
        assertTrue(e.getMessage().startsWith("Ligne 2"));
        assertThrows(IllegalArgumentException.class, () -> JeuReference.lire("https://x.cm"));
    }

    @Test
    void jeuLivreConformeAuCahierDesCharges() throws Exception {
        Rapport r = EvaluateurPolitique.evaluer(moteur, JeuReference.embarque());
        assertEquals(0, r.fauxNegatifs(), "Toutes les URL de phishing doivent être au moins SUSPECT");
        assertEquals(0, r.legitimesBloques(), "Aucun site légitime ne doit être bloqué");
        assertTrue(r.conforme());
        assertEquals(1.0, r.tauxDetection());
        assertTrue(r.reglesJamaisDeclenchees().isEmpty(), "Règles jamais déclenchées : " + r.reglesJamaisDeclenchees());
    }

    @Test
    void fauxPositifConnuSignale() throws Exception {
        Rapport r = EvaluateurPolitique.evaluer(moteur, JeuReference.embarque());
        assertTrue(r.cas().stream().anyMatch(c -> c.url().contains("orange-recettes-cuisine")
                && c.classement() == Classement.FAUX_POSITIF));
    }

    @Test
    void fauxNegatifRendLaPolitiqueNonConforme() {
        Rapport r = EvaluateurPolitique.evaluer(moteur, JeuReference.lire("PHISHING https://www.google.com/search?q=x"));
        assertEquals(1, r.fauxNegatifs());
        assertEquals(0.0, r.tauxDetection());
        assertFalse(r.conforme());
    }
}
