
package tn.itsfax.annuaire_scolaire_api.controller;

import tn.itsfax.annuaire_scolaire_api.dto.response.TypeEtablissementResponse;
import tn.itsfax.annuaire_scolaire_api.service.TypeEtablissementService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/types-etablissements")
public class TypeEtablissementController {

    private final TypeEtablissementService service;

    public TypeEtablissementController(TypeEtablissementService service) {
        this.service = service;
    }

    @GetMapping
    public List<TypeEtablissementResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public TypeEtablissementResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }
}
