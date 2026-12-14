package cm.enspd.phishguard.backend.audit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JournalAuditRepository extends JpaRepository<JournalAudit, Long> {

    List<JournalAudit> findByActionOrderByIdAsc(String action);
}
