
package tn.itsfax.annuaire_scolaire_api.dto.response;

public record CoordonneeResponsableResponse(
        Long id,
        Long responsableId,
        String typeCoord,
        String valeur,
        Boolean principale,
        String note
) {
}
