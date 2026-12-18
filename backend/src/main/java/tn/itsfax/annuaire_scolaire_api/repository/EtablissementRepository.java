package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.itsfax.annuaire_scolaire_api.entity.Etablissement;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtablissementRepository extends JpaRepository<Etablissement, Long> {
    Optional<Etablissement> findByCodeSource(String codeSource);
    List<Etablissement> findByDelegationId(Long delegationId);
    List<Etablissement> findByTypeEtablissementId(Long typeId);
    List<Etablissement> findByNomArContaining(String nomAr);

    List<Etablissement> findByNomFrContainingIgnoreCase(String nom);
    Page<Etablissement> findAll(Pageable pageable);

    Page<Etablissement> findByNomArContaining(
            String nomAr, Pageable pageable);

    Page<Etablissement> findByNomFrContainingIgnoreCase(
            String nomFr, Pageable pageable);

    Page<Etablissement> findByDelegationId(
            Long delegationId, Pageable pageable);

    Page<Etablissement> findByTypeEtablissementId(
            Long typeId, Pageable pageable);
    boolean existsByIdAndActifTrue(Long id);
}
