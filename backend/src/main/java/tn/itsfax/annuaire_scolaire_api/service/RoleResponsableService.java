
package tn.itsfax.annuaire_scolaire_api.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.itsfax.annuaire_scolaire_api.dto.response.RoleResponsableResponse;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.RoleResponsableRepository;

@Service
@Transactional(readOnly = true)
public class RoleResponsableService {

    private final RoleResponsableRepository repository;
    private final AnnuaireMapper mapper;

    public RoleResponsableService(
            RoleResponsableRepository repository,
            AnnuaireMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Page<RoleResponsableResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public RoleResponsableResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rôle de responsable introuvable : " + id));
    }

    public RoleResponsableResponse getByCode(String code) {
        return repository.findByCode(code)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rôle de responsable introuvable : " + code));
    }
}
