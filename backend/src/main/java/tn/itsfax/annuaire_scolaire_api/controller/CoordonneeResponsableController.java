
package tn.itsfax.annuaire_scolaire_api.controller;

import java.util.List;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import tn.itsfax.annuaire_scolaire_api.dto.response.CoordonneeResponsableResponse;
import tn.itsfax.annuaire_scolaire_api.service.CoordonneeResponsableService;

@RestController
@RequestMapping("/api/v1/coordonnees-responsables")
public class CoordonneeResponsableController {

    private final CoordonneeResponsableService service;

    public CoordonneeResponsableController(
            CoordonneeResponsableService service) {
        this.service = service;
    }

    @GetMapping
    public Page<CoordonneeResponsableResponse> getAll(
           @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{id}")
    public CoordonneeResponsableResponse getById(
            @PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/responsable/{responsableId}")
    public List<CoordonneeResponsableResponse> getByResponsableId(
            @PathVariable Long responsableId) {
        return service.getByResponsableId(responsableId);
    }
}
