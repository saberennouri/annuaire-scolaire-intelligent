package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itsfax.annuaire_scolaire_api.entity.ImportBatch;

public interface ImportBatchRepository extends JpaRepository<ImportBatch,Long> {
}
