
package tn.itsfax.annuaire_scolaire_api.controller;

import tn.itsfax.annuaire_scolaire_api.dto.response.DelegationResponse;
import tn.itsfax.annuaire_scolaire_api.service.DelegationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/delegations")
public class DelegationController {

    private final DelegationService service;

    public DelegationController(DelegationService service) {
        this.service = service;
    }

    @GetMapping
    public List<DelegationResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public DelegationResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }
}
