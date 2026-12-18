
package tn.itsfax.annuaire_scolaire_api.controller;

import tn.itsfax.annuaire_scolaire_api.dto.response.InspectionResponse;
import tn.itsfax.annuaire_scolaire_api.service.InspectionService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.itsfax.annuaire_scolaire_api.dto.request.InspectionRequest;

import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/v1/inspections")
public class InspectionController {

    private final InspectionService service;

    public InspectionController(InspectionService service) {
        this.service = service;
    }

    @GetMapping
    public Page<InspectionResponse> getAll(
            @PageableDefault(size = 10, sort = "nomAr")
            Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{id}")
    public InspectionResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/search")
    public Page<InspectionResponse> search(
            @RequestParam String nom,
            @PageableDefault(size = 10, sort = "nomAr")
            Pageable pageable) {
        return service.searchByNomAr(nom, pageable);
    }

    @GetMapping("/delegation/{delegationId}")
    public Page<InspectionResponse> getByDelegation(
            @PathVariable Long delegationId,
            @PageableDefault(size = 10, sort = "nomAr")
            Pageable pageable) {
        return service.getByDelegation(delegationId, pageable);
    }

    @PostMapping
    public ResponseEntity<InspectionResponse> create(
            @Valid @RequestBody InspectionRequest request) {

        InspectionResponse response = service.create(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        service.deactivate(id);
        return ResponseEntity.noContent().build();
    }
}
