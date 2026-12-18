package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.itsfax.annuaire_scolaire_api.entity.TypeEtablissement;

import java.util.Optional;

@Repository
public interface TypeEtablissementRepository extends JpaRepository<TypeEtablissement, Long> {

    Optional<TypeEtablissement> findByCode(String code);
}
