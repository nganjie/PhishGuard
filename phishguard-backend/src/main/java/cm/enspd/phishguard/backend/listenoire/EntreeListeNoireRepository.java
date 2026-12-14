package cm.enspd.phishguard.backend.listenoire;

import cm.enspd.phishguard.runtime.SourceListe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntreeListeNoireRepository extends JpaRepository<EntreeListeNoire, Long> {

    boolean existsBySourceAndValeur(SourceListe source, String valeur);

    List<EntreeListeNoire> findAllByOrderByIdDesc();
}
