
package tn.itsfax.annuaire_scolaire_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ResponsableRequest(

        @NotBlank(message = "Le nom complet est obligatoire")
        @Size(max = 255, message = "Le nom complet ne doit pas dépasser 255 caractères")
        String nomComplet,

        @Size(max = 255, message = "Le nom arabe ne doit pas dépasser 255 caractères")
        String nomAr,

        @Size(max = 150, message = "La fonction ne doit pas dépasser 150 caractères")
        String fonctionLibre,

        @NotNull(message = "Le statut actif est obligatoire")
        Boolean actif
) {
}
