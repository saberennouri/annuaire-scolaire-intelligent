
package tn.itsfax.annuaire_scolaire_api.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.itsfax.annuaire_scolaire_api.dto.response.CoordonneeEtablissementResponse;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.CoordonneeEtablissementRepository;

@Service
@Transactional(readOnly = true)
public class CoordonneeEtablissementService {

    private final CoordonneeEtablissementRepository repository;
    private final AnnuaireMapper mapper;

    public CoordonneeEtablissementService(
            CoordonneeEtablissementRepository repository,
            AnnuaireMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Page<CoordonneeEtablissementResponse> getAll(
            Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public CoordonneeEtablissementResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Coordonnée de l'établissement introuvable : " + id));
    }

    public List<CoordonneeEtablissementResponse> getByEtablissementId(
            Long etablissementId) {
        return repository.findByEtablissementId(etablissementId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}
