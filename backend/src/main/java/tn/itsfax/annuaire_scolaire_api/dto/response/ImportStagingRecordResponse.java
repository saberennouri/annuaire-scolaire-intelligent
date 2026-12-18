
package tn.itsfax.annuaire_scolaire_api.dto.response;

import java.time.LocalDateTime;

public record ImportStagingRecordResponse(
        Long id,
        Long importBatchId,
        String sourceRecordKey,
        String donneesBrutes,
        String statut,
        String messageErreur,
        LocalDateTime createdAt
) {
}
