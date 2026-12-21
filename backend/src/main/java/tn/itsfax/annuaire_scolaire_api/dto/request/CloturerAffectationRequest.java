package tn.itsfax.annuaire_scolaire_api.dto.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CloturerAffectationRequest(
        @NotNull(message = "la date de cloture est obligatoire")
        LocalDate dateFin
) {
}
