
package tn.itsfax.annuaire_scolaire_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record EtablissementRequest(

        @Size(max = 100, message = "Le code source ne doit pas dépasser 100 caractères")
        String codeSource,

        @NotBlank(message = "Le nom arabe est obligatoire")
        @Size(max = 255, message = "Le nom arabe ne doit pas dépasser 255 caractères")
        String nomAr,

        @Size(max = 255, message = "Le nom français ne doit pas dépasser 255 caractères")
        String nomFr,

        @Size(max = 500, message = "L'adresse ne doit pas dépasser 500 caractères")
        String adresse,

        @Positive(message = "L'identifiant de délégation doit être positif")
        Long delegationId,

        @NotNull(message = "Le type d'établissement est obligatoire")
        @Positive(message = "L'identifiant du type doit être positif")
        Long typeEtablissementId,

        @Positive(message = "L'identifiant du document source doit être positif")
        Long sourceDocumentId,

        @Size(max = 1000, message = "La note source ne doit pas dépasser 1000 caractères")
        String noteSource,

        @NotNull(message = "Le statut actif est obligatoire")
        Boolean actif
) {
}
