
package tn.itsfax.annuaire_scolaire_api.controller;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import tn.itsfax.annuaire_scolaire_api.dto.response.RoleResponsableResponse;
import tn.itsfax.annuaire_scolaire_api.service.RoleResponsableService;

@RestController
@RequestMapping("/api/v1/roles-responsables")
public class RoleResponsableController {

    private final RoleResponsableService service;

    public RoleResponsableController(RoleResponsableService service) {
        this.service = service;
    }

    @GetMapping
    public Page<RoleResponsableResponse> getAll(
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{id}")
    public RoleResponsableResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/code/{code}")
    public RoleResponsableResponse getByCode(
            @PathVariable String code) {
        return service.getByCode(code);
    }
}
