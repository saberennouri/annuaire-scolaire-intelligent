
package tn.itsfax.annuaire_scolaire_api.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import tn.itsfax.annuaire_scolaire_api.dto.request.EtablissementRequest;
import tn.itsfax.annuaire_scolaire_api.dto.response.EtablissementResponse;
import tn.itsfax.annuaire_scolaire_api.service.EtablissementService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.web.bind.annotation.PutMapping;


import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/api/v1/etablissements")
public class EtablissementController {

    private final EtablissementService service;

    public EtablissementController(EtablissementService service) {
        this.service = service;
    }

    @GetMapping
    public Page<EtablissementResponse> getAll(
            @PageableDefault(size = 10, sort = "nomAr")
            Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{id}")
    public EtablissementResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/search")
    public Page<EtablissementResponse> search(
            @RequestParam String nom,
            @RequestParam(defaultValue = "ar") String langue,
            @PageableDefault(size = 10, sort = "nomAr")
            Pageable pageable) {

        if ("ar".equalsIgnoreCase(langue)) {
            return service.searchByNomAr(nom, pageable);
        }

        if ("fr".equalsIgnoreCase(langue)) {
            return service.searchByNomFr(nom, pageable);
        }

        throw new IllegalArgumentException(
                "La langue doit être 'ar' ou 'fr'.");
    }

    @GetMapping("/delegation/{delegationId}")
    public Page<EtablissementResponse> getByDelegation(
            @PathVariable Long delegationId,
            @PageableDefault(size = 10, sort = "nomAr")
            Pageable pageable) {
        return service.getByDelegation(delegationId, pageable);
    }

    @GetMapping("/type/{typeId}")
    public Page<EtablissementResponse> getByType(
            @PathVariable Long typeId,
            @PageableDefault(size = 10, sort = "nomAr")
            Pageable pageable) {
        return service.getByType(typeId, pageable);
    }
    @PostMapping
    public ResponseEntity<EtablissementResponse> create(
            @Valid @RequestBody EtablissementRequest request) {

        EtablissementResponse response = service.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }



    @PutMapping("/{id}")
    @Operation(
            summary = "Modifier un établissement",
            description = "Modifie les informations d'un établissement existant."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Établissement modifié avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou code source déjà utilisé"),
            @ApiResponse(responseCode = "404", description = "Établissement, délégation ou type introuvable")
    })
    public ResponseEntity<EtablissementResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody EtablissementRequest request) {

        EtablissementResponse response = service.update(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Désactiver un établissement",
            description = "Effectue une désactivation logique sans supprimer les données."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Établissement désactivé avec succès"),
            @ApiResponse(responseCode = "404", description = "Établissement introuvable")
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }


}
