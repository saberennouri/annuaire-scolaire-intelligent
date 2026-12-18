package tn.itsfax.annuaire_scolaire_api.service;

import com.fasterxml.jackson.databind.introspect.Annotated;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.itsfax.annuaire_scolaire_api.dto.response.SourceDocumentResponse;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.SourceDocumentRepository;

@Service
@Transactional
public class SourceDocumentService {
    private final SourceDocumentRepository sourceDocumentRepository;
    private final AnnuaireMapper annuaireMapper;
    public SourceDocumentService(SourceDocumentRepository sourceDocumentRepository, AnnuaireMapper annuaireMapper) {
        this.sourceDocumentRepository = sourceDocumentRepository;
        this.annuaireMapper = annuaireMapper;
    }
    public Page<SourceDocumentResponse> getAll(Pageable pageable) {
        return sourceDocumentRepository.findAll(pageable).map(annuaireMapper::toResponse);
        }
        public SourceDocumentResponse getById(Long id) {
        return  sourceDocumentRepository.findById(id)
                .map(annuaireMapper::toResponse)
                .orElseThrow(()-> new ResourceNotFoundException("Source Document not found with id: " + id));
        }
}
