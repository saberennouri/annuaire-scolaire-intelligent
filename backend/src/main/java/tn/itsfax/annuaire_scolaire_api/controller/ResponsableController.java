
package tn.itsfax.annuaire_scolaire_api.controller;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tn.itsfax.annuaire_scolaire_api.dto.request.ResponsableRequest;
import tn.itsfax.annuaire_scolaire_api.dto.response.ResponsableResponse;
import tn.itsfax.annuaire_scolaire_api.service.ResponsableService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/v1/responsables")
@Tag(
        name = "Responsables",
        description = "Gestion des responsables des établissements scolaires"
)
public class ResponsableController {

    private final ResponsableService service;

    public ResponsableController(ResponsableService service) {
        this.service = service;
    }

    @Operation(
            summary = "Lister les responsables",
            description = "Retourne la liste paginée des responsables."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès"),
            @ApiResponse(responseCode = "400", description = "Paramètres de pagination invalides")
    })
    @GetMapping
    public Page<ResponsableResponse> getAll(
            @PageableDefault(size = 10, sort = "nomComplet")
            Pageable pageable) {
        return service.getAll(pageable);
    }
    @Operation(
            summary = "Consulter un responsable",
            description = "Récupère un responsable à partir de son identifiant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Responsable trouvé"),
            @ApiResponse(responseCode = "404", description = "Responsable introuvable")
    })
    @GetMapping("/{id}")
    public ResponsableResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }
    @Operation(
            summary = "Rechercher des responsables",
            description = "Recherche les responsables par nom complet, sans distinction de casse."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Recherche effectuée avec succès"),
            @ApiResponse(responseCode = "400", description = "Paramètres invalides")
    })
    @GetMapping("/search")
    public Page<ResponsableResponse> search(
            @RequestParam String nom,
            @PageableDefault(size = 10, sort = "nomComplet")
            Pageable pageable) {
        return service.searchByNom(nom, pageable);
    }
    @Operation(
            summary = "Créer un responsable",
            description = "Crée un nouveau responsable après validation des données."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Responsable créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur")
    })
    @PostMapping
    public ResponseEntity<ResponsableResponse> create(
            @Valid @RequestBody ResponsableRequest request) {

        ResponsableResponse response = service.create(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(
            summary = "Modifier un responsable",
            description = "Met à jour les informations d'un responsable existant."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Responsable modifié avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Responsable introuvable")
    })
    @PutMapping("/{id}")
    public ResponsableResponse update(
            @PathVariable Long id,
            @Valid @RequestBody ResponsableRequest request) {

        return service.update(id, request);
    }



    @Operation(
            summary = "Désactiver un responsable",
            description = "Désactive un responsable sans supprimer son enregistrement ni ses affectations."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Responsable désactivé avec succès"),
            @ApiResponse(responseCode = "404", description = "Responsable introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }


}
