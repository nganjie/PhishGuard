package cm.enspd.phishguard.backend.analyse;

import cm.enspd.phishguard.backend.commun.ExceptionApi;
import cm.enspd.phishguard.backend.politique.MoteurActif;
import cm.enspd.phishguard.runtime.Declenchement;
import cm.enspd.phishguard.runtime.ExtracteurUrls;
import cm.enspd.phishguard.runtime.ResultatAnalyse;
import cm.enspd.phishguard.runtime.Verdict;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/** Analyse une URL ou les liens d'un message avec le moteur en service, historise et diffuse les alertes. */
@Service
public class ServiceAnalyse {

    public static final int LONGUEUR_MAX_URL = 2048;
    public static final int LIENS_MAX_PAR_MESSAGE = 20;

    private static final Logger LOG = LoggerFactory.getLogger(ServiceAnalyse.class);

    private final MoteurActif moteurActif;
    private final AnalyseRepository analyses;
    private final DiffuseurAlertes alertes;

    public ServiceAnalyse(MoteurActif moteurActif, AnalyseRepository analyses, DiffuseurAlertes alertes) {
        this.moteurActif = moteurActif;
        this.analyses = analyses;
        this.alertes = alertes;
    }

    public record ResultatMessageDto(int nombreLiens, List<ResultatDto> liens, List<String> liensIgnores) { }

    public ResultatDto analyser(String url, Canal canal) {
        if (url == null || url.isBlank()) throw ExceptionApi.invalide("URL vide");
        if (url.length() > LONGUEUR_MAX_URL) throw ExceptionApi.invalide("URL trop longue (" + LONGUEUR_MAX_URL + " caractères au plus)");

        MoteurActif.Etat etat = moteurActif.etat();
        ResultatAnalyse r;
        try {
            r = etat.moteur().analyser(url.strip());
        } catch (IllegalArgumentException e) {
            throw ExceptionApi.invalide(e.getMessage());
        }
        Instant date = Instant.now();
        historiser(r, etat, canal, date);
        ResultatDto dto = ResultatDto.de(r, etat.numero(), date);
        if (r.verdict() != Verdict.SUR) alertes.diffuser(dto);
        return dto;
    }

    /** Analyse chaque lien du message ; le texte du message n'est ni stocké ni journalisé. */
    public ResultatMessageDto analyserMessage(String texte) {
        if (texte == null || texte.isBlank()) throw ExceptionApi.invalide("Message vide");
        List<String> liens = ExtracteurUrls.extraire(texte);
        if (liens.size() > LIENS_MAX_PAR_MESSAGE) {
            throw ExceptionApi.invalide("Trop de liens dans le message (" + LIENS_MAX_PAR_MESSAGE + " au plus)");
        }
        List<ResultatDto> resultats = new ArrayList<>();
        List<String> ignores = new ArrayList<>();
        for (String lien : liens) {
            try {
                resultats.add(analyser(lien, Canal.MESSAGE));
            } catch (ExceptionApi e) {
                ignores.add(lien);
            }
        }
        return new ResultatMessageDto(resultats.size(), resultats, ignores);
    }

    /** Un incident de base de données ne doit pas priver l'utilisateur de son verdict. */
    private void historiser(ResultatAnalyse r, MoteurActif.Etat etat, Canal canal, Instant date) {
        try {
            Analyse a = new Analyse(etat.versionId(), r.url(), r.hote(), r.score(), r.verdict(), r.decision(),
                    canal, r.dureeMs(), date);
            for (Declenchement d : r.declenchements()) a.ajouter(d.regle(), d.score(), d.raisons());
            analyses.save(a);
        } catch (RuntimeException e) {
            LOG.error("Analyse non historisée : {}", e.getMessage());
        }
    }
}
