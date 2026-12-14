package cm.enspd.phishguard.backend.politique;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VersionPolitiqueRepository extends JpaRepository<VersionPolitique, UUID> {

    Optional<VersionPolitique> findByActiveTrue();

    List<VersionPolitique> findAllByOrderByNumeroDesc();

    @Query("select coalesce(max(v.numero), 0) from VersionPolitique v")
    int numeroMaximal();

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("update VersionPolitique v set v.active = false where v.active = true")
    int desactiverToutes();
}
