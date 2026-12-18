
package tn.itsfax.annuaire_scolaire_api.service;

import tn.itsfax.annuaire_scolaire_api.dto.response.TypeEtablissementResponse;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.TypeEtablissementRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TypeEtablissementService {

    private final TypeEtablissementRepository repository;
    private final AnnuaireMapper mapper;

    public TypeEtablissementService(
            TypeEtablissementRepository repository,
            AnnuaireMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<TypeEtablissementResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public TypeEtablissementResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Type d'établissement introuvable : " + id));
    }
}
