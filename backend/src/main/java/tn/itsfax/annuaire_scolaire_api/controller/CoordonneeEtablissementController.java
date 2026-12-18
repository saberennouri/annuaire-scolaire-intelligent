
package tn.itsfax.annuaire_scolaire_api.controller;

import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import tn.itsfax.annuaire_scolaire_api.dto.response.CoordonneeEtablissementResponse;
import tn.itsfax.annuaire_scolaire_api.service.CoordonneeEtablissementService;

@RestController
@RequestMapping("/api/v1/coordonnees-etablissements")
public class CoordonneeEtablissementController {

    private final CoordonneeEtablissementService service;

    public CoordonneeEtablissementController(
            CoordonneeEtablissementService service) {
        this.service = service;
    }

    @GetMapping
    public Page<CoordonneeEtablissementResponse> getAll(
           @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{id}")
    public CoordonneeEtablissementResponse getById(
            @PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/etablissement/{etablissementId}")
    public List<CoordonneeEtablissementResponse> getByEtablissementId(
            @PathVariable Long etablissementId) {
        return service.getByEtablissementId(etablissementId);
    }
}
