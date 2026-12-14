package cm.enspd.phishguard.backend.audit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.Immutable;

import java.time.Instant;
import java.util.UUID;

/** Trace d'une action sensible (validation, déploiement, retour arrière…). Insertion seule. */
@Entity
@Immutable
@Table(name = "journal_audit")
public class JournalAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "utilisateur_id")
    private UUID utilisateurId;

    @Column(nullable = false)
    private String action;

    private String cible;

    @Column(name = "date_action", nullable = false)
    private Instant dateAction;

    protected JournalAudit() { }

    public JournalAudit(UUID utilisateurId, String action, String cible) {
        this.utilisateurId = utilisateurId;
        this.action = action;
        this.cible = cible;
        this.dateAction = Instant.now();
    }

    public Long getId() { return id; }
    public UUID getUtilisateurId() { return utilisateurId; }
    public String getAction() { return action; }
    public String getCible() { return cible; }
    public Instant getDateAction() { return dateAction; }
}
