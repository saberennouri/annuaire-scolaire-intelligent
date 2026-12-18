
package tn.itsfax.annuaire_scolaire_api.dto.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AffectationResponsableRequest(

        @NotNull(message = "Le responsable est obligatoire")
        @Positive(message = "L'identifiant du responsable doit être positif")
        Long responsableId,

        @NotNull(message = "Le rôle est obligatoire")
        @Positive(message = "L'identifiant du rôle doit être positif")
        Long roleResponsableId,

        @Positive(message = "L'identifiant de l'établissement doit être positif")
        Long etablissementId,

        @Positive(message = "L'identifiant de l'inspection doit être positif")
        Long inspectionId,

        LocalDate dateDebut,

        LocalDate dateFin,

        @Size(max = 150, message = "La fonction source ne doit pas dépasser 150 caractères")
        String fonctionSource
) {
}
