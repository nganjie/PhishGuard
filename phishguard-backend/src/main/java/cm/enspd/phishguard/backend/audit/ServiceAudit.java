package cm.enspd.phishguard.backend.audit;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/** Journalise les actions sensibles dans JOURNAL_AUDIT, même si l'opération appelante échoue ensuite. */
@Service
public class ServiceAudit {

    private final JournalAuditRepository journal;

    public ServiceAudit(JournalAuditRepository journal) {
        this.journal = journal;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void enregistrer(UUID utilisateur, String action, String cible) {
        String c = cible == null ? null : cible.length() > 255 ? cible.substring(0, 255) : cible;
        journal.save(new JournalAudit(utilisateur, action, c));
    }
}
