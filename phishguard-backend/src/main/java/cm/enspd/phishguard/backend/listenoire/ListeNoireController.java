package cm.enspd.phishguard.backend.listenoire;

import cm.enspd.phishguard.runtime.SourceListe;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/listes-noires")
@Tag(name = "Listes noires", description = "Ajout manuel d'URL ou de domaines malveillants")
@SecurityRequirement(name = "jwt")
public class ListeNoireController {

    private final ServiceListeNoire service;

    public ListeNoireController(ServiceListeNoire service) {
        this.service = service;
    }

    public record NouvelleEntree(@NotNull SourceListe source, @NotBlank @Size(max = 2048) String valeur) { }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Ajouter une URL ou un domaine à une liste noire (développeur), effet immédiat")
    public ServiceListeNoire.EntreeDto ajouter(@Valid @RequestBody NouvelleEntree entree,
                                               @AuthenticationPrincipal Jwt jeton) {
        return service.ajouter(entree.source(), entree.valeur(), UUID.fromString(jeton.getSubject()));
    }

    @GetMapping
    @Operation(summary = "Entrées ajoutées manuellement, de la plus récente à la plus ancienne")
    public List<ServiceListeNoire.EntreeDto> lister() {
        return service.lister();
    }
}
