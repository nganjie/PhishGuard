package cm.enspd.phishguard.backend.proposition;

import cm.enspd.phishguard.backend.audit.ServiceAudit;
import cm.enspd.phishguard.backend.commun.ExceptionApi;
import cm.enspd.phishguard.backend.commun.PageDto;
import cm.enspd.phishguard.backend.politique.DemarrageMoteur;
import cm.enspd.phishguard.backend.politique.VersionPolitique;
import cm.enspd.phishguard.backend.politique.VersionPolitiqueRepository;
import cm.enspd.phishguard.runtime.ChargeurPolitique;
import cm.enspd.phishguard.runtime.RegleDetection;
import cm.enspd.phishguard.verification.Diagnostic;
import cm.enspd.phishguard.verification.RapportVerification;
import cm.enspd.phishguard.verification.VerificateurDsl;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Propositions de règles des analystes et circuit de validation par les développeurs
 * (exigences F-06, F-07, F-08, F-12 et F-15).
 * Le texte proposé est vérifié par {@link VerificateurDsl} (syntaxe du DSL et contraintes OCL)
 * dans le contexte de la politique en service : ses marques et listes de mots sont utilisables.
 */
@Service
public class ServicePropositions {

    static final int TITRE_MAX = 150;
    static final int TEXTE_MAX = 20_000;
    static final int TAILLE_MAX = 100;

    private final PropositionRepository propositions;
    private final VersionPolitiqueRepository versions;
    private final ServiceAudit audit;

    public ServicePropositions(PropositionRepository propositions, VersionPolitiqueRepository versions, ServiceAudit audit) {
        this.propositions = propositions;
        this.versions = versions;
        this.audit = audit;
    }

    public record PropositionDto(UUID id, String titre, String texteDsl, StatutProposition statut, UUID auteurId,
                                 UUID relecteurId, UUID versionId, String motifRefus, Instant dateCreation,
                                 Instant dateSoumission, Instant dateDecision) {
        static PropositionDto de(PropositionRegle p) {
            return new PropositionDto(p.getId(), p.getTitre(), p.getTexteDsl(), p.getStatut(), p.getAuteurId(),
                    p.getRelecteurId(), p.getVersionId(), p.getMotifRefus(), p.getDateCreation(),
                    p.getDateSoumission(), p.getDateDecision());
        }
    }

    /** Vérifie un texte sans l'enregistrer (F-15). */
    @Transactional(readOnly = true)
    public RapportVerification verifier(String texte) {
        if (texte == null || texte.length() > TEXTE_MAX) {
            throw ExceptionApi.invalide("Texte DSL absent ou de plus de " + TEXTE_MAX + " caractères");
        }
        return VerificateurDsl.verifier(texte, politiqueDeReference());
    }

    @Transactional
    public PropositionDto creer(String titre, String texte, boolean soumettre, UUID auteur) {
        controlerChamps(titre, texte);
        PropositionRegle p = new PropositionRegle(auteur, titre.strip(), texte);
        if (soumettre) soumettre(p);
        propositions.save(p);
        audit.enregistrer(auteur, soumettre ? "SOUMISSION_PROPOSITION" : "CREATION_PROPOSITION", "proposition " + p.getId());
        return PropositionDto.de(p);
    }

    /** Modification d'un brouillon par son auteur, avec soumission éventuelle. */
    @Transactional
    public PropositionDto modifier(UUID id, String titre, String texte, boolean soumettre, UUID auteur) {
        controlerChamps(titre, texte);
        PropositionRegle p = propositions.findById(id)
                .filter(x -> x.getAuteurId().equals(auteur))
                .orElseThrow(() -> ExceptionApi.introuvable("Proposition inconnue : " + id));
        if (p.getStatut() != StatutProposition.BROUILLON) {
            throw ExceptionApi.conflit("Seul un brouillon peut être modifié (statut actuel : " + p.getStatut() + ")");
        }
        p.modifier(titre.strip(), texte);
        if (soumettre) soumettre(p);
        audit.enregistrer(auteur, soumettre ? "SOUMISSION_PROPOSITION" : "MODIFICATION_PROPOSITION", "proposition " + id);
        return PropositionDto.de(p);
    }

    /** Décision d'un développeur : prise en revue, validation, refus motivé, déploiement, retrait. */
    @Transactional
    public PropositionDto changerStatut(UUID id, StatutProposition cible, String motif, UUID versionId, UUID developpeur) {
        if (cible == null) throw ExceptionApi.invalide("Statut cible absent");
        PropositionRegle p = propositions.findById(id)
                .orElseThrow(() -> ExceptionApi.introuvable("Proposition inconnue : " + id));
        if (!p.getStatut().peutPasserParDeveloppeurA(cible)) {
            throw ExceptionApi.conflit("Transition interdite : " + p.getStatut() + " → " + cible);
        }
        String motifNettoye = motif == null ? null : motif.strip();
        switch (cible) {
            case VALIDEE -> {
                if (p.getAuteurId().equals(developpeur)) {
                    throw new ExceptionApi(HttpStatus.FORBIDDEN, "ACCES_REFUSE",
                            "L'auteur d'une proposition ne peut pas la valider lui-même");
                }
            }
            case REFUSEE -> {
                if (motifNettoye == null || motifNettoye.isEmpty()) {
                    throw ExceptionApi.invalide("Un refus doit être motivé");
                }
                if (motifNettoye.length() > 1000) throw ExceptionApi.invalide("Motif de plus de 1000 caractères");
            }
            case DEPLOYEE -> controlerDeploiement(p, versionId);
            default -> { }
        }
        p.passerA(cible, developpeur, motifNettoye, versionId);
        propositions.saveAndFlush(p);
        audit.enregistrer(developpeur, "STATUT_PROPOSITION_" + cible, "proposition " + id);
        return PropositionDto.de(p);
    }

    /** L'analyste ne voit que ses propositions (F-12), le développeur les voit toutes. */
    @Transactional(readOnly = true)
    public PageDto<PropositionDto> lister(UUID utilisateur, boolean developpeur, StatutProposition statut, int page, int taille) {
        if (page < 0 || taille < 1 || taille > TAILLE_MAX) {
            throw ExceptionApi.invalide("Pagination invalide (taille entre 1 et " + TAILLE_MAX + ")");
        }
        Specification<PropositionRegle> spec = (r, q, cb) -> cb.conjunction();
        if (!developpeur) spec = spec.and((r, q, cb) -> cb.equal(r.get("auteurId"), utilisateur));
        if (statut != null) spec = spec.and((r, q, cb) -> cb.equal(r.get("statut"), statut));
        Page<PropositionRegle> resultat = propositions.findAll(spec,
                PageRequest.of(page, taille, Sort.by(Sort.Direction.DESC, "dateCreation")));
        return PageDto.de(resultat, resultat.getContent().stream().map(PropositionDto::de).toList());
    }

    @Transactional(readOnly = true)
    public PropositionDto lire(UUID id, UUID utilisateur, boolean developpeur) {
        return PropositionDto.de(trouverVisible(id, utilisateur, developpeur));
    }

    @Transactional(readOnly = true)
    public RapportVerification verifierEnregistree(UUID id, UUID utilisateur, boolean developpeur) {
        return verifier(trouverVisible(id, utilisateur, developpeur).getTexteDsl());
    }

    private PropositionRegle trouverVisible(UUID id, UUID utilisateur, boolean developpeur) {
        return propositions.findById(id)
                .filter(p -> developpeur || p.getAuteurId().equals(utilisateur))
                .orElseThrow(() -> ExceptionApi.introuvable("Proposition inconnue : " + id));
    }

    private void soumettre(PropositionRegle p) {
        RapportVerification rapport = verifier(p.getTexteDsl());
        if (!rapport.valide()) {
            throw new ExceptionApi(HttpStatus.BAD_REQUEST, "DSL_INVALIDE",
                    "La proposition contient des erreurs : corrigez-les avant de la soumettre",
                    rapport.erreurs().stream().map(ServicePropositions::formater).toList());
        }
        p.soumettre();
    }

    /** La version citée doit exister et contenir toutes les règles de la proposition. */
    private void controlerDeploiement(PropositionRegle p, UUID versionId) {
        if (versionId == null) throw ExceptionApi.invalide("Indiquez la version de politique qui contient la règle (versionId)");
        VersionPolitique v = versions.findById(versionId)
                .orElseThrow(() -> ExceptionApi.introuvable("Version de politique inconnue : " + versionId));
        Set<String> presentes = ChargeurPolitique.depuisTexte(v.getPolitiqueJson()).regles().stream()
                .map(RegleDetection::identifiant).collect(Collectors.toSet());
        List<String> manquantes = VerificateurDsl.verifier(p.getTexteDsl(), politiqueDeReference()).regles().stream()
                .filter(r -> !presentes.contains(r)).toList();
        if (!manquantes.isEmpty()) {
            throw new ExceptionApi(HttpStatus.BAD_REQUEST, "REGLE_ABSENTE_DE_LA_VERSION",
                    "La version " + v.getNumero() + " ne contient pas les règles proposées", manquantes);
        }
    }

    /** Texte DSL de la version active, sinon celui embarqué dans l'application. */
    private String politiqueDeReference() {
        return versions.findByActiveTrue().map(VersionPolitique::getTexteDsl).orElseGet(ServicePropositions::dslEmbarque);
    }

    private static String dslEmbarque() {
        try {
            return new ClassPathResource(DemarrageMoteur.DSL_EMBARQUE).getContentAsString(StandardCharsets.UTF_8);
        } catch (IOException e) {
            return "";
        }
    }

    private static void controlerChamps(String titre, String texte) {
        if (titre == null || titre.isBlank() || titre.strip().length() > TITRE_MAX) {
            throw ExceptionApi.invalide("Titre obligatoire, " + TITRE_MAX + " caractères au plus");
        }
        if (texte == null || texte.isBlank() || texte.length() > TEXTE_MAX) {
            throw ExceptionApi.invalide("Texte DSL obligatoire, " + TEXTE_MAX + " caractères au plus");
        }
    }

    static String formater(Diagnostic d) {
        return "ligne " + d.ligne() + ", colonne " + d.colonne() + " : " + d.message();
    }
}
