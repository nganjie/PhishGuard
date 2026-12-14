package cm.enspd.phishguard.backend.proposition;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface PropositionRepository extends JpaRepository<PropositionRegle, UUID>, JpaSpecificationExecutor<PropositionRegle> {
}
