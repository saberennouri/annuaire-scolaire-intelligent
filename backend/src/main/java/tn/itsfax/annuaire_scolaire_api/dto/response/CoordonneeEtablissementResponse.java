
package tn.itsfax.annuaire_scolaire_api.dto.response;

public record CoordonneeEtablissementResponse(
        Long id,
        Long etablissementId,
        String typeCoord,
        String valeur,
        Boolean principale,
        String note
) {
}
