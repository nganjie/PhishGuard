package cm.enspd.phishguard.backend.analyse;

import cm.enspd.phishguard.backend.commun.PageDto;
import cm.enspd.phishguard.runtime.Verdict;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Analyse", description = "Verdict d'une URL ou d'un message, alertes en direct, historique")
public class AnalyseController {

    private final ServiceAnalyse analyse;
    private final ServiceHistorique historique;
    private final DiffuseurAlertes alertes;

    public AnalyseController(ServiceAnalyse analyse, ServiceHistorique historique, DiffuseurAlertes alertes) {
        this.analyse = analyse;
        this.historique = historique;
        this.alertes = alertes;
    }

    public record Message(@NotBlank @Size(max = 10_000) String texte) { }

    @GetMapping("/analyse")
    @Operation(summary = "Analyser une URL (public, 60 requêtes par minute et par adresse IP)")
    public ResultatDto analyserUrl(@RequestParam String url) {
        return analyse.analyser(url, Canal.URL);
    }

    @PostMapping(value = "/analyse/message", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Analyser tous les liens d'un message collé (SMS, WhatsApp, e-mail) ; le message n'est pas stocké")
    public ServiceAnalyse.ResultatMessageDto analyserMessage(@Valid @RequestBody Message message) {
        return analyse.analyserMessage(message.texte());
    }

    @PostMapping(value = "/analyse/message", consumes = MediaType.TEXT_PLAIN_VALUE)
    @Operation(summary = "Variante texte brut de l'analyse d'un message")
    public ServiceAnalyse.ResultatMessageDto analyserMessageTexte(@RequestBody @Size(max = 10_000) String texte) {
        return analyse.analyserMessage(texte);
    }

    @GetMapping(value = "/alertes/flux", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    @SecurityRequirement(name = "jwt")
    @Operation(summary = "Flux SSE des verdicts SUSPECT et DANGEREUX (jeton en en-tête ou ?access_token=)")
    public SseEmitter flux() {
        return alertes.abonner();
    }

    @GetMapping("/analyses")
    @SecurityRequirement(name = "jwt")
    @Operation(summary = "Historique paginé, filtrable par verdict et par période (dates incluses, AAAA-MM-JJ)")
    public PageDto<ServiceHistorique.AnalyseDto> historique(
            @RequestParam(required = false) Verdict verdict,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate du,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate au,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return historique.rechercher(verdict, du, au, page, size);
    }
}
