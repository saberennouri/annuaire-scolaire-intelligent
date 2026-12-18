
package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itsfax.annuaire_scolaire_api.entity.CoordonneeEtablissement;

import java.util.List;

public interface CoordonneeEtablissementRepository extends JpaRepository<CoordonneeEtablissement, Long> {

    List<CoordonneeEtablissement> findByEtablissementId(Long etablissementId);
}
