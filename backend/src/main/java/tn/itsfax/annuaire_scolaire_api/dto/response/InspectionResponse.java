
package tn.itsfax.annuaire_scolaire_api.dto.response;

public record InspectionResponse(
        Long id,
        String codeSource,
        String nomAr,
        String nomFr,
        String adresse,
        Long delegationId,
        String delegationNom,
        Boolean actif
) {
}
