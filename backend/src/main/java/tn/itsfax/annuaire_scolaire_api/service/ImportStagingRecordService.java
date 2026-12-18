
package tn.itsfax.annuaire_scolaire_api.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.itsfax.annuaire_scolaire_api.dto.response.ImportStagingRecordResponse;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.ImportStagingRecordRepository;

@Service
@Transactional(readOnly = true)
public class ImportStagingRecordService {

    private final ImportStagingRecordRepository repository;
    private final AnnuaireMapper mapper;

    public ImportStagingRecordService(
            ImportStagingRecordRepository repository,
            AnnuaireMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Page<ImportStagingRecordResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public ImportStagingRecordResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Enregistrement de staging introuvable : " + id));
    }
}
