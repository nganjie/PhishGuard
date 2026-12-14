package cm.enspd.phishguard.backend.proposition;

import cm.enspd.phishguard.backend.commun.PageDto;
import cm.enspd.phishguard.verification.RapportVerification;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/propositions")
@Tag(name = "Propositions", description = "Règles proposées par les analystes et circuit de validation")
@SecurityRequirement(name = "jwt")
public class PropositionController {

    private final ServicePropositions service;

    public PropositionController(ServicePropositions service) {
        this.service = service;
    }

    public record EditionDto(String titre, String texteDsl, boolean soumettre) { }

    public record DecisionDto(StatutProposition statut, String motif, UUID versionId) { }

    public record TexteDto(String texteDsl) { }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une proposition (brouillon, ou soumise si soumettre = true et la syntaxe est valide) — analyste")
    public ServicePropositions.PropositionDto creer(@RequestBody EditionDto corps, @AuthenticationPrincipal Jwt jeton) {
        return service.creer(corps.titre(), corps.texteDsl(), corps.soumettre(), utilisateur(jeton));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier son brouillon, et le soumettre éventuellement — analyste auteur")
    public ServicePropositions.PropositionDto modifier(@PathVariable UUID id, @RequestBody EditionDto corps,
                                                        @AuthenticationPrincipal Jwt jeton) {
        return service.modifier(id, corps.titre(), corps.texteDsl(), corps.soumettre(), utilisateur(jeton));
    }

    @GetMapping
    @Operation(summary = "Lister les propositions : les siennes pour un analyste, toutes pour un développeur")
    public PageDto<ServicePropositions.PropositionDto> lister(@RequestParam(required = false) StatutProposition statut,
                                                              @RequestParam(defaultValue = "0") int page,
                                                              @RequestParam(defaultValue = "20") int taille,
                                                              @AuthenticationPrincipal Jwt jeton) {
        return service.lister(utilisateur(jeton), developpeur(jeton), statut, page, taille);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Détail d'une proposition, avec son statut et le motif d'un refus")
    public ServicePropositions.PropositionDto lire(@PathVariable UUID id, @AuthenticationPrincipal Jwt jeton) {
        return service.lire(id, utilisateur(jeton), developpeur(jeton));
    }

    @PostMapping(value = "/syntaxe", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Vérifier un texte DSL sans l'enregistrer : syntaxe et contraintes OCL, avec ligne et colonne")
    public RapportVerification verifier(@RequestBody TexteDto corps) {
        return service.verifier(corps.texteDsl());
    }

    @PostMapping(value = "/syntaxe", consumes = MediaType.TEXT_PLAIN_VALUE)
    @Operation(summary = "Variante texte brut de la vérification")
    public RapportVerification verifierTexte(@RequestBody String texte) {
        return service.verifier(texte);
    }

    @PostMapping("/{id}/syntaxe")
    @Operation(summary = "Vérifier le texte enregistré d'une proposition")
    public RapportVerification verifierEnregistree(@PathVariable UUID id, @AuthenticationPrincipal Jwt jeton) {
        return service.verifierEnregistree(id, utilisateur(jeton), developpeur(jeton));
    }

    @PatchMapping("/{id}/statut")
    @Operation(summary = "Changer le statut : EN_REVUE, VALIDEE, REFUSEE (motif), DEPLOYEE (versionId), RETIREE — développeur")
    public ServicePropositions.PropositionDto decider(@PathVariable UUID id, @RequestBody DecisionDto corps,
                                                       @AuthenticationPrincipal Jwt jeton) {
        return service.changerStatut(id, corps.statut(), corps.motif(), corps.versionId(), utilisateur(jeton));
    }

    private static UUID utilisateur(Jwt jeton) {
        return UUID.fromString(jeton.getSubject());
    }

    private static boolean developpeur(Jwt jeton) {
        return "DEVELOPPEUR".equals(jeton.getClaimAsString("role"));
    }
}
