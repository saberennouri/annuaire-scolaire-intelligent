package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.itsfax.annuaire_scolaire_api.entity.Inspection;


import java.util.List;
import java.util.Optional;

@Repository
public interface InspectionRepository extends JpaRepository<Inspection, Long> {
    Optional<Inspection> findByCodeSource(String codeSource);

    List<Inspection> findByNomArContaining(String nomAr);

    List<Inspection> findByDelegationId(Long delegationId);

    Page<Inspection> findAll(Pageable pageable);

    Page<Inspection> findByNomArContaining(
            String nomAr, Pageable pageable);

    Page<Inspection> findByDelegationId(
            Long delegationId, Pageable pageable);
    boolean existsByIdAndActifTrue(Long id);

    boolean existsByCodeSource(String codeSource);
}
