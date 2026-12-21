
package tn.itsfax.annuaire_scolaire_api.controller;


import java.util.List;

import jakarta.validation.Valid;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.itsfax.annuaire_scolaire_api.dto.request.AffectationResponsableRequest;
import tn.itsfax.annuaire_scolaire_api.dto.request.CloturerAffectationRequest;
import tn.itsfax.annuaire_scolaire_api.dto.response.AffectationResponsableResponse;
import tn.itsfax.annuaire_scolaire_api.service.AffectationResponsableService;

@RestController
@RequestMapping("/api/v1/affectations-responsables")
public class AffectationResponsableController {

    private final AffectationResponsableService service;

    public AffectationResponsableController(
            AffectationResponsableService service) {
        this.service = service;
    }

    // GET : Liste paginée des affectations
    @GetMapping
    public Page<AffectationResponsableResponse> getAll(
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {

        return service.getAll(pageable);
    }

    // GET : Affectation par identifiant
    @GetMapping("/{id}")
    public AffectationResponsableResponse getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    // GET : Affectations par responsable
    @GetMapping("/responsable/{responsableId}")
    public List<AffectationResponsableResponse> getByResponsableId(
            @PathVariable Long responsableId) {

        return service.getByResponsableId(responsableId);
    }

    // GET : Affectations par établissement
    @GetMapping("/etablissement/{etablissementId}")
    public List<AffectationResponsableResponse> getByEtablissementId(
            @PathVariable Long etablissementId) {

        return service.getByEtablissementId(etablissementId);
    }

    // GET : Affectations par inspection
    @GetMapping("/inspection/{inspectionId}")
    public List<AffectationResponsableResponse> getByInspectionId(
            @PathVariable Long inspectionId) {

        return service.getByInspectionId(inspectionId);
    }

    // POST : Créer une affectation
    @PostMapping
    public ResponseEntity<AffectationResponsableResponse> create(
            @Valid @RequestBody AffectationResponsableRequest request) {

        AffectationResponsableResponse response =
                service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // PUT : Modifier une affectation
    @PutMapping("/{id}")
    public ResponseEntity<AffectationResponsableResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody AffectationResponsableRequest request) {

        AffectationResponsableResponse response =
                service.update(id, request);

        return ResponseEntity.ok(response);
    }

    // PATCH : Clôturer une affectation
    @PatchMapping("/{id}/cloturer")
    public ResponseEntity<AffectationResponsableResponse> cloturer(
            @PathVariable Long id,
            @Valid @RequestBody CloturerAffectationRequest request) {

        AffectationResponsableResponse response =
                service.cloturer(id, request.dateFin());

        return ResponseEntity.ok(response);
    }
}
