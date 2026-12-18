
package tn.itsfax.annuaire_scolaire_api.dto.response;

public record EtablissementResponse(
        Long id,
        String codeSource,
        String nomAr,
        String nomFr,
        String adresse,
        Long delegationId,
        String delegationNom,
        Long typeEtablissementId,
        String typeEtablissementLibelle,
        Boolean actif
) {
}
