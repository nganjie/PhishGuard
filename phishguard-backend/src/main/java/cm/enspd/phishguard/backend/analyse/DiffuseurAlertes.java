package cm.enspd.phishguard.backend.analyse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Pousse les verdicts SUSPECT et DANGEREUX aux tableaux de bord connectés (Server-Sent Events, F-04). */
@Component
public class DiffuseurAlertes {

    private static final Logger LOG = LoggerFactory.getLogger(DiffuseurAlertes.class);

    private final List<SseEmitter> abonnes = new CopyOnWriteArrayList<>();

    public SseEmitter abonner() {
        SseEmitter e = new SseEmitter(0L);
        e.onCompletion(() -> abonnes.remove(e));
        e.onTimeout(() -> abonnes.remove(e));
        e.onError(x -> abonnes.remove(e));
        abonnes.add(e);
        envoyer(e, SseEmitter.event().name("connexion").data("{\"abonnes\":" + abonnes.size() + "}"));
        return e;
    }

    public void diffuser(ResultatDto resultat) {
        for (SseEmitter e : abonnes) {
            envoyer(e, SseEmitter.event().name("alerte").data(resultat));
        }
    }

    public int nombreAbonnes() {
        return abonnes.size();
    }

    /** Commentaire périodique : garde la connexion ouverte à travers les proxys et détecte les clients partis. */
    @Scheduled(fixedRate = 25_000)
    void maintenir() {
        for (SseEmitter e : abonnes) {
            envoyer(e, SseEmitter.event().comment("ping"));
        }
    }

    private void envoyer(SseEmitter e, SseEmitter.SseEventBuilder evenement) {
        try {
            e.send(evenement);
        } catch (IOException | IllegalStateException x) {
            LOG.debug("Abonné SSE déconnecté : {}", x.getMessage());
            abonnes.remove(e);
            e.completeWithError(x);
        }
    }
}
