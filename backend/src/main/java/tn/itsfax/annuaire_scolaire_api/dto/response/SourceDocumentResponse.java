
package tn.itsfax.annuaire_scolaire_api.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record SourceDocumentResponse(
        Long id,
        String nomFichier,
        String typeDocument,
        LocalDate dateDocument,
        String description,
        LocalDateTime createdAt
) {
}
