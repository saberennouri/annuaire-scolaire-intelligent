package tn.itsfax.annuaire_scolaire_api.dto.response;

public record DelegationResponse(
        Long id,
        String code,
        String nomAr,
        String nomFr,
        Boolean actif

) {
}
