package cm.enspd.phishguard.backend.analyse;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;

public interface AnalyseRepository extends JpaRepository<Analyse, Long>, JpaSpecificationExecutor<Analyse> {

    /** Les déclenchements suivent par suppression en cascade (clé étrangère ON DELETE CASCADE). */
    @Modifying
    @Query("delete from Analyse a where a.dateAnalyse < :limite")
    int supprimerAvant(@Param("limite") Instant limite);
}
