package tn.itsfax.annuaire_scolaire_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.itsfax.annuaire_scolaire_api.entity.SourceDocument;

public interface SourceDocumentRepository extends JpaRepository<SourceDocument, Long> {
}
