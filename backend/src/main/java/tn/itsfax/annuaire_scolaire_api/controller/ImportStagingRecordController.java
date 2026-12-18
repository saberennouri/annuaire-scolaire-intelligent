
package tn.itsfax.annuaire_scolaire_api.controller;

import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import tn.itsfax.annuaire_scolaire_api.dto.response.ImportStagingRecordResponse;
import tn.itsfax.annuaire_scolaire_api.service.ImportStagingRecordService;

@RestController
@RequestMapping("/api/v1/import-staging-records")
public class ImportStagingRecordController {

    private final ImportStagingRecordService service;

    public ImportStagingRecordController(
            ImportStagingRecordService service) {
        this.service = service;
    }

    @GetMapping
    public Page<ImportStagingRecordResponse> getAll(
            @ParameterObject
            @PageableDefault(size = 20) Pageable pageable) {
        return service.getAll(pageable);
    }

    @GetMapping("/{id}")
    public ImportStagingRecordResponse getById(
            @PathVariable Long id) {
        return service.getById(id);
    }
}
