package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itsfax.annuaire_scolaire_api.entity.AffectationResponsable;

import java.util.List;

public interface AffectationResponsableRepository extends JpaRepository<AffectationResponsable,Long> {
    List<AffectationResponsable> findByResponsableId(Long id);

    List<AffectationResponsable> findByEtablissementId(Long etablissementId);
    List<AffectationResponsable> findByInspectionId(Long inspectionId);
}
