
package tn.itsfax.annuaire_scolaire_api.dto.response;

public record ResponsableResponse(
        Long id,
        String nomComplet,
        String nomAr,
        String fonctionLibre,
        Boolean actif
) {
}
