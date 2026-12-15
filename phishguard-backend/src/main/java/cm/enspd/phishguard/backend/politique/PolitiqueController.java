package cm.enspd.phishguard.backend.politique;

import cm.enspd.phishguard.backend.commun.ExceptionApi;
import cm.enspd.phishguard.evaluation.EvaluateurPolitique;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/politiques")
@Tag(name = "Politiques", description = "Versions de politique et rechargement à chaud du moteur")
@SecurityRequirement(name = "jwt")
public class PolitiqueController {

    private final ServicePolitiques politiques;

    public PolitiqueController(ServicePolitiques politiques) {
        this.politiques = politiques;
    }

    @PostMapping(value = "/versions", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Déposer une version : politique JSON générée par Acceleo + texte DSL (développeur)")
    public ServicePolitiques.VersionDto deposer(@RequestPart("politique") MultipartFile politique,
                                                @RequestPart("dsl") MultipartFile dsl,
                                                @AuthenticationPrincipal Jwt jeton) {
        return politiques.deposer(lire(politique), lire(dsl), utilisateur(jeton));
    }

    @PostMapping("/versions/{id}/activer")
    @Operation(summary = "Activer une version, ou revenir à une version antérieure, sans redémarrage (développeur)")
    public ServicePolitiques.VersionDto activer(@PathVariable UUID id, @AuthenticationPrincipal Jwt jeton) {
        return politiques.activer(id, utilisateur(jeton));
    }

    @PostMapping("/versions/{id}/test")
    @Operation(summary = "Mode test : évaluer une version sur le jeu d'URL de référence, ou sur un jeu étiqueté envoyé "
            + "en texte brut (« PHISHING url » / « LEGITIME url » par ligne) ; rapport des faux positifs et faux négatifs")
    public EvaluateurPolitique.Rapport tester(@PathVariable UUID id,
                                              @RequestBody(required = false) @Size(max = 200_000) String jeu) {
        return politiques.tester(id, jeu);
    }

    @GetMapping("/versions")
    @Operation(summary = "Lister les versions déposées, de la plus récente à la plus ancienne")
    public List<ServicePolitiques.VersionDto> lister() {
        return politiques.lister();
    }

    @GetMapping("/active")
    @Operation(summary = "Politique en service : version, seuils, règles et texte DSL")
    public ServicePolitiques.PolitiqueActiveDto active() {
        return politiques.active();
    }

    static UUID utilisateur(Jwt jeton) {
        return UUID.fromString(jeton.getSubject());
    }

    private static String lire(MultipartFile f) {
        try {
            return new String(f.getBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw ExceptionApi.invalide("Fichier illisible : " + f.getOriginalFilename());
        }
    }
}
