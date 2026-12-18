
package tn.itsfax.annuaire_scolaire_api.service;

import tn.itsfax.annuaire_scolaire_api.dto.response.DelegationResponse;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.DelegationRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class DelegationService {

    private final DelegationRepository repository;
    private final AnnuaireMapper mapper;

    public DelegationService(
            DelegationRepository repository,
            AnnuaireMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<DelegationResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public DelegationResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Délégation introuvable : " + id));
    }
}
