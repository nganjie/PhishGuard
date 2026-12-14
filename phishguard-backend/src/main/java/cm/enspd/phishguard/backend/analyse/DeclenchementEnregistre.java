package cm.enspd.phishguard.backend.analyse;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.List;

/** Règle déclenchée lors d'une analyse (table DECLENCHEMENT). */
@Entity
@Table(name = "declenchement")
public class DeclenchementEnregistre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "analyse_id")
    private Analyse analyse;

    @Column(nullable = false)
    private String regle;

    @Column(nullable = false)
    private int score;

    /** Raisons lisibles, une par ligne. */
    @Column(nullable = false)
    private String raisons;

    protected DeclenchementEnregistre() { }

    DeclenchementEnregistre(Analyse analyse, String regle, int score, String raisons) {
        this.analyse = analyse;
        this.regle = regle;
        this.score = score;
        this.raisons = raisons;
    }

    public String getRegle() { return regle; }
    public int getScore() { return score; }
    public List<String> getRaisons() { return raisons.isEmpty() ? List.of() : List.of(raisons.split("\n")); }
}
