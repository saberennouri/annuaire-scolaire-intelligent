package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.itsfax.annuaire_scolaire_api.entity.Delegation;

import java.util.Optional;

@Repository
public interface DelegationRepository extends JpaRepository<Delegation, Long> {

    Optional<Delegation> findByCode(String code);
}
