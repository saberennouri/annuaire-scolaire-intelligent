package tn.itsfax.annuaire_scolaire_api.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import tn.itsfax.annuaire_scolaire_api.entity.Responsable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResponsableRepository
        extends JpaRepository<Responsable, Long> {

    List<Responsable> findByNomCompletContainingIgnoreCase(String nom);

    List<Responsable> findByNomArContaining(String nomAr);
    Page<Responsable> findAll(Pageable pageable);

    Page<Responsable> findByNomCompletContainingIgnoreCase(
            String nom, Pageable pageable);
    boolean existsByIdAndActifTrue(Long id);
}
