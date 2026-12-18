
package tn.itsfax.annuaire_scolaire_api.controller;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import tn.itsfax.annuaire_scolaire_api.dto.response.ImportBatchResponse;
import tn.itsfax.annuaire_scolaire_api.service.ImportBatchService;

@RestController
@RequestMapping("/api/v1/import-batches")
public class ImportBatchController {

    private final ImportBatchService service;

    public ImportBatchController(ImportBatchService service) {
        this.service = service;
    }

    @GetMapping
    public Page<ImportBatchResponse> getAll(
            @ParameterObject
            @PageableDefault(size = 20)
            Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{id}")
    public ImportBatchResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }
}
