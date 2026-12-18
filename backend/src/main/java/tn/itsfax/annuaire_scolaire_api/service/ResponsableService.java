
package tn.itsfax.annuaire_scolaire_api.service;

import tn.itsfax.annuaire_scolaire_api.dto.request.ResponsableRequest;
import tn.itsfax.annuaire_scolaire_api.dto.response.ResponsableResponse;
import tn.itsfax.annuaire_scolaire_api.entity.Responsable;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.ResponsableRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ResponsableService {

    private final ResponsableRepository repository;
    private final AnnuaireMapper mapper;

    public ResponsableService(
            ResponsableRepository repository,
            AnnuaireMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Page<ResponsableResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public ResponsableResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Responsable introuvable : " + id));
    }

    public Page<ResponsableResponse> searchByNom(
            String nom, Pageable pageable) {
        return repository.findByNomCompletContainingIgnoreCase(
                        nom, pageable)
                .map(mapper::toResponse);
    }

    @Transactional
    public ResponsableResponse create(ResponsableRequest request) {

        Responsable entity = new Responsable();

        entity.setNomComplet(request.nomComplet());
        entity.setNomAr(request.nomAr());
        entity.setFonctionLibre(request.fonctionLibre());
        entity.setActif(request.actif());

        Responsable saved = repository.save(entity);

        return mapper.toResponse(saved);
    }

    @Transactional
    public ResponsableResponse update(Long id, ResponsableRequest request) {

        Responsable entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Responsable introuvable : " + id));

        entity.setNomComplet(request.nomComplet());
        entity.setNomAr(request.nomAr());
        entity.setFonctionLibre(request.fonctionLibre());
        entity.setActif(request.actif());

        Responsable updated = repository.save(entity);

        return mapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {

        Responsable entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Responsable introuvable : " + id));

        entity.setActif(false);

        repository.save(entity);
    }

}
