
package tn.itsfax.annuaire_scolaire_api.dto.response;

import java.time.LocalDateTime;

public record ImportBatchResponse(
        Long id,
        Long sourceDocumentId,
        String nomImport,
        String statut,
        Integer nombreLus,
        Integer nombreImportes,
        Integer nombreErreurs,
        String messageErreur,
        LocalDateTime startedAt,
        LocalDateTime finishedAt,
        LocalDateTime createdAt
) {
}
