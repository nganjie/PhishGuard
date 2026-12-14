package cm.enspd.phishguard.backend.proposition;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.time.Instant;
import java.util.UUID;

/** Règle rédigée dans le DSL par un analyste, relue puis déployée par un développeur (table PROPOSITION_REGLE). */
@Entity
@Table(name = "proposition_regle")
public class PropositionRegle {

    @Id
    private UUID id;

    @Column(name = "auteur_id", nullable = false)
    private UUID auteurId;

    @Column(name = "relecteur_id")
    private UUID relecteurId;

    @Column(name = "version_id")
    private UUID versionId;

    @Column(nullable = false)
    private String titre;

    @Column(name = "texte_dsl", nullable = false)
    private String texteDsl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutProposition statut;

    @Column(name = "motif_refus")
    private String motifRefus;

    @Column(name = "date_creation", nullable = false)
    private Instant dateCreation;

    @Column(name = "date_soumission")
    private Instant dateSoumission;

    @Column(name = "date_decision")
    private Instant dateDecision;

    /** Verrouillage optimiste : deux développeurs ne peuvent pas décider en même temps. */
    @Version
    @Column(nullable = false)
    private long revision;

    protected PropositionRegle() { }

    public PropositionRegle(UUID auteurId, String titre, String texteDsl) {
        this.id = UUID.randomUUID();
        this.auteurId = auteurId;
        this.titre = titre;
        this.texteDsl = texteDsl;
        this.statut = StatutProposition.BROUILLON;
        this.dateCreation = Instant.now();
    }

    void modifier(String titre, String texteDsl) {
        this.titre = titre;
        this.texteDsl = texteDsl;
    }

    void soumettre() {
        this.statut = StatutProposition.SOUMISE;
        this.dateSoumission = Instant.now();
    }

    void passerA(StatutProposition cible, UUID developpeur, String motif, UUID version) {
        this.statut = cible;
        switch (cible) {
            case EN_REVUE -> this.relecteurId = developpeur;
            case VALIDEE -> {
                this.relecteurId = developpeur;
                this.dateDecision = Instant.now();
            }
            case REFUSEE -> {
                this.relecteurId = developpeur;
                this.motifRefus = motif;
                this.dateDecision = Instant.now();
            }
            case DEPLOYEE -> this.versionId = version;
            default -> { }
        }
    }

    public UUID getId() { return id; }
    public UUID getAuteurId() { return auteurId; }
    public UUID getRelecteurId() { return relecteurId; }
    public UUID getVersionId() { return versionId; }
    public String getTitre() { return titre; }
    public String getTexteDsl() { return texteDsl; }
    public StatutProposition getStatut() { return statut; }
    public String getMotifRefus() { return motifRefus; }
    public Instant getDateCreation() { return dateCreation; }
    public Instant getDateSoumission() { return dateSoumission; }
    public Instant getDateDecision() { return dateDecision; }
}
