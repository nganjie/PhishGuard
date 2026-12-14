package cm.enspd.phishguard.runtime;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ExtracteurUrlsTest {

    @Test
    void extraitLesLiensDUnSms() {
        assertEquals(List.of("https://mtn-momo-bonus.xyz/login", "www.orange.cm", "promo-noel.buzz/actualites"),
                ExtracteurUrls.extraire("Bonus ! https://mtn-momo-bonus.xyz/login, voir www.orange.cm et promo-noel.buzz/actualites."));
    }

    @Test
    void ignoreLesAdressesEMail() {
        assertEquals(List.of("https://www.mtn.cm/momo"),
                ExtracteurUrls.extraire("Écrivez à support@mtn.cm ou consultez https://www.mtn.cm/momo"));
    }

    @Test
    void sansLienRenvoieUneListeVide() {
        assertEquals(List.of(), ExtracteurUrls.extraire("Bonjour, rappelez-moi demain."));
        assertEquals(List.of(), ExtracteurUrls.extraire(null));
    }

    @Test
    void dedoublonne() {
        assertEquals(List.of("https://a-b.cm/x"), ExtracteurUrls.extraire("https://a-b.cm/x puis https://a-b.cm/x"));
    }
}
