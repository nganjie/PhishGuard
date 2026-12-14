package cm.enspd.phishguard.backend.analyse;

import cm.enspd.phishguard.backend.commun.ErreurApi;
import cm.enspd.phishguard.backend.config.ProprietesPhishGuard;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;

/** API publique d'analyse : 60 requêtes par minute et par adresse IP, puis 429 (section 3.8). */
@Component
public class FiltreLimiteDebit extends OncePerRequestFilter {

    private static final Set<String> CHEMINS = Set.of("/api/v1/analyse", "/api/v1/analyse/message");

    private final LimiteurDebit limiteur;
    private final ObjectMapper json;

    public FiltreLimiteDebit(ProprietesPhishGuard proprietes, ObjectMapper json) {
        this.limiteur = new LimiteurDebit(proprietes.securite().analysesParMinute());
        this.json = json;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest requete) {
        return !CHEMINS.contains(requete.getRequestURI());
    }

    @Override
    protected void doFilterInternal(HttpServletRequest requete, HttpServletResponse reponse, FilterChain chaine)
            throws ServletException, IOException {
        long minute = System.currentTimeMillis() / 60_000;
        if (limiteur.autoriser(requete.getRemoteAddr(), minute)) {
            chaine.doFilter(requete, reponse);
            return;
        }
        reponse.setStatus(429);
        reponse.setHeader("Retry-After", String.valueOf(60 - (System.currentTimeMillis() / 1000) % 60));
        reponse.setContentType(MediaType.APPLICATION_JSON_VALUE);
        reponse.setCharacterEncoding("UTF-8");
        json.writeValue(reponse.getOutputStream(), ErreurApi.de("TROP_DE_REQUETES",
                "Limite de " + limiteur.maximumParMinute() + " analyses par minute atteinte"));
    }

    @Scheduled(fixedRate = 60_000)
    void nettoyer() {
        limiteur.nettoyer(System.currentTimeMillis() / 60_000);
    }
}
