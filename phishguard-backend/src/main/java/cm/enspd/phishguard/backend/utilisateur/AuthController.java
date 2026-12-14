package cm.enspd.phishguard.backend.utilisateur;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentification")
public class AuthController {

    private final ServiceAuthentification authentification;

    public AuthController(ServiceAuthentification authentification) {
        this.authentification = authentification;
    }

    public record DemandeConnexion(@NotBlank @Size(max = 254) String email,
                                   @NotBlank @Size(max = 200) String motDePasse) { }

    public record ProfilDto(UUID id, String nom, String email, Role role) { }

    public record ReponseConnexion(String jeton, String type, Instant expireLe, ProfilDto utilisateur) { }

    @PostMapping("/login")
    @Operation(summary = "Connexion : renvoie un jeton JWT à passer dans l'en-tête Authorization: Bearer")
    public ReponseConnexion connecter(@Valid @RequestBody DemandeConnexion demande) {
        var c = authentification.connecter(demande.email(), demande.motDePasse());
        Utilisateur u = c.utilisateur();
        return new ReponseConnexion(c.jeton().valeur(), "Bearer", c.jeton().expireLe(),
                new ProfilDto(u.getId(), u.getNom(), u.getEmail(), u.getRole()));
    }
}
