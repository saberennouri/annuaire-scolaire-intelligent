package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itsfax.annuaire_scolaire_api.entity.RoleResponsable;

import java.util.Optional;

public interface RoleResponsableRepository extends JpaRepository<RoleResponsable,Long> {

    Optional<RoleResponsable> findByCode(String code);


}
