
package tn.itsfax.annuaire_scolaire_api.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.itsfax.annuaire_scolaire_api.dto.response.CoordonneeResponsableResponse;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.CoordonneeResponsableRepository;

@Service
@Transactional(readOnly = true)
public class CoordonneeResponsableService {

    private final CoordonneeResponsableRepository repository;
    private final AnnuaireMapper mapper;

    public CoordonneeResponsableService(
            CoordonneeResponsableRepository repository,
            AnnuaireMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Page<CoordonneeResponsableResponse> getAll(
            Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public CoordonneeResponsableResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Coordonnée du responsable introuvable : " + id));
    }

    public List<CoordonneeResponsableResponse> getByResponsableId(
            Long responsableId) {
        return repository.findByResponsableId(responsableId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
