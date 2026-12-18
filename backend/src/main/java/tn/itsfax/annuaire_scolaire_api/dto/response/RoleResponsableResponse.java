package tn.itsfax.annuaire_scolaire_api.dto.response;

public record RoleResponsableResponse(
        Long id,
        String code,
        String libelleFr,
        String libelleAr
) {
}
