package cm.enspd.phishguard.backend.analyse;

import cm.enspd.phishguard.runtime.Verdict;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import org.hibernate.annotations.BatchSize;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Analyse historisée (exigence F-13). Le texte d'un message collé n'est jamais stocké, seules ses URL. */
@Entity
@Table(name = "\"analyse\"")
public class Analyse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "version_id")
    private UUID versionId;

    @Column(nullable = false)
    private String url;

    @Column(nullable = false)
    private String hote;

    @Column(nullable = false)
    private int score;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Verdict verdict;

    @Column(nullable = false)
    private String decision;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Canal canal;

    @Column(name = "duree_ms", nullable = false)
    private double dureeMs;

    @Column(name = "date_analyse", nullable = false)
    private Instant dateAnalyse;

    @OneToMany(mappedBy = "analyse", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id")
    @BatchSize(size = 100)
    private List<DeclenchementEnregistre> declenchements = new ArrayList<>();

    protected Analyse() { }

    public Analyse(UUID versionId, String url, String hote, int score, Verdict verdict, String decision,
                   Canal canal, double dureeMs, Instant dateAnalyse) {
        this.versionId = versionId;
        this.url = url;
        this.hote = hote.length() > 255 ? hote.substring(0, 255) : hote;
        this.score = score;
        this.verdict = verdict;
        this.decision = decision;
        this.canal = canal;
        this.dureeMs = dureeMs;
        this.dateAnalyse = dateAnalyse;
    }

    public void ajouter(String regle, int score, List<String> raisons) {
        declenchements.add(new DeclenchementEnregistre(this, regle, score, String.join("\n", raisons)));
    }

    public Long getId() { return id; }
    public UUID getVersionId() { return versionId; }
    public String getUrl() { return url; }
    public String getHote() { return hote; }
    public int getScore() { return score; }
    public Verdict getVerdict() { return verdict; }
    public String getDecision() { return decision; }
    public Canal getCanal() { return canal; }
    public double getDureeMs() { return dureeMs; }
    public Instant getDateAnalyse() { return dateAnalyse; }
    public List<DeclenchementEnregistre> getDeclenchements() { return declenchements; }
}
