
package tn.itsfax.annuaire_scolaire_api.dto.response;

import java.time.LocalDate;

public record AffectationResponsableResponse(
        Long id,
        Long responsableId,
        String responsableNom,
        Long roleResponsableId,
        String roleCode,
        String roleLibelleFr,
        Long etablissementId,
        String etablissementNom,
        Long inspectionId,
        String inspectionNom,
        LocalDate dateDebut,
        LocalDate dateFin,
        String fonctionSource
) {
}
