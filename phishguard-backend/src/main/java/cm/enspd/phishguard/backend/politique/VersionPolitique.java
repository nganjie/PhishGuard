package cm.enspd.phishguard.backend.politique;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

/**
 * Version déposée d'une politique : le JSON produit par Acceleo (chargé à chaud) et le texte DSL
 * dont il provient. Une seule version est active à la fois.
 */
@Entity
@Table(name = "version_politique")
public class VersionPolitique {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private int numero;

    @Column(name = "nom_politique", nullable = false)
    private String nomPolitique;

    @Column(name = "nombre_regles", nullable = false)
    private int nombreRegles;

    @Basic(fetch = FetchType.LAZY)
    @Column(name = "texte_dsl_complet", nullable = false)
    private String texteDsl;

    @Basic(fetch = FetchType.LAZY)
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "politique_json", nullable = false)
    private String politiqueJson;

    @Column(name = "deposee_par")
    private UUID deposeePar;

    @Column(name = "date_depot", nullable = false)
    private Instant dateDepot;

    @Column(name = "deployee_par")
    private UUID deployeePar;

    @Column(name = "date_activation")
    private Instant dateActivation;

    @Column(nullable = false)
    private boolean active;

    protected VersionPolitique() { }

    public VersionPolitique(int numero, String nomPolitique, int nombreRegles, String texteDsl,
                            String politiqueJson, UUID deposeePar) {
        this.id = UUID.randomUUID();
        this.numero = numero;
        this.nomPolitique = nomPolitique;
        this.nombreRegles = nombreRegles;
        this.texteDsl = texteDsl;
        this.politiqueJson = politiqueJson;
        this.deposeePar = deposeePar;
        this.dateDepot = Instant.now();
    }

    void activer(UUID par) {
        this.active = true;
        this.deployeePar = par;
        this.dateActivation = Instant.now();
    }

    public UUID getId() { return id; }
    public int getNumero() { return numero; }
    public String getNomPolitique() { return nomPolitique; }
    public int getNombreRegles() { return nombreRegles; }
    public String getTexteDsl() { return texteDsl; }
    public String getPolitiqueJson() { return politiqueJson; }
    public UUID getDeposeePar() { return deposeePar; }
    public Instant getDateDepot() { return dateDepot; }
    public UUID getDeployeePar() { return deployeePar; }
    public Instant getDateActivation() { return dateActivation; }
    public boolean isActive() { return active; }
}
