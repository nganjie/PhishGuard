package cm.enspd.phishguard.backend.utilisateur;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

/** Analyste ou développeur intégrateur. */
@Entity
@Table(name = "utilisateur")
public class Utilisateur {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "mot_de_passe_hash", nullable = false)
    private String motDePasseHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private boolean actif = true;

    @Column(name = "tentatives_echouees", nullable = false)
    private int tentativesEchouees;

    @Column(name = "bloque_jusqu_a")
    private Instant bloqueJusquA;

    @Column(name = "date_creation", nullable = false)
    private Instant dateCreation;

    protected Utilisateur() { }

    public Utilisateur(String nom, String email, String motDePasseHash, Role role) {
        this.id = UUID.randomUUID();
        this.nom = nom;
        this.email = email;
        this.motDePasseHash = motDePasseHash;
        this.role = role;
        this.dateCreation = Instant.now();
    }

    public boolean estBloque(Instant maintenant) {
        return bloqueJusquA != null && bloqueJusquA.isAfter(maintenant);
    }

    /** Enregistre un échec ; renvoie vrai si le compte vient d'être bloqué. */
    public boolean enregistrerEchec(int maximum, Instant bloqueJusqua) {
        tentativesEchouees++;
        if (tentativesEchouees >= maximum) {
            tentativesEchouees = 0;
            this.bloqueJusquA = bloqueJusqua;
            return true;
        }
        return false;
    }

    public void enregistrerSucces() {
        tentativesEchouees = 0;
        bloqueJusquA = null;
    }

    public UUID getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getMotDePasseHash() { return motDePasseHash; }
    public Role getRole() { return role; }
    public boolean isActif() { return actif; }
    public int getTentativesEchouees() { return tentativesEchouees; }
    public Instant getBloqueJusquA() { return bloqueJusquA; }
}
