package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itsfax.annuaire_scolaire_api.entity.CoordonneeResponsable;

import java.util.List;

public interface CoordonneeResponsableRepository extends JpaRepository<CoordonneeResponsable,Long> {

    List<CoordonneeResponsable> findByResponsableId(Long responsableId );
}
