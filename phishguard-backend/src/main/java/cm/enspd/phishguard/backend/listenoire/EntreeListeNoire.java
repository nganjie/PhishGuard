package cm.enspd.phishguard.backend.listenoire;

import cm.enspd.phishguard.runtime.SourceListe;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

/** URL ou domaine ajouté par un développeur à une liste noire (F-14). */
@Entity
@Table(name = "entree_liste_noire")
public class EntreeListeNoire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SourceListe source;

    @Column(nullable = false)
    private String valeur;

    @Column(name = "ajoute_par")
    private UUID ajoutePar;

    @Column(name = "date_ajout", nullable = false)
    private Instant dateAjout;

    protected EntreeListeNoire() { }

    public EntreeListeNoire(SourceListe source, String valeur, UUID ajoutePar) {
        this.source = source;
        this.valeur = valeur;
        this.ajoutePar = ajoutePar;
        this.dateAjout = Instant.now();
    }

    public Long getId() { return id; }
    public SourceListe getSource() { return source; }
    public String getValeur() { return valeur; }
    public UUID getAjoutePar() { return ajoutePar; }
    public Instant getDateAjout() { return dateAjout; }
}
