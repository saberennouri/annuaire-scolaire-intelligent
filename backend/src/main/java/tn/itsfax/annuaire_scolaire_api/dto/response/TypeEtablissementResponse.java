package tn.itsfax.annuaire_scolaire_api.dto.response;

public record TypeEtablissementResponse(
        Long id,
        String code,
        String libelleFr,
        String libelleAr
) {
}
