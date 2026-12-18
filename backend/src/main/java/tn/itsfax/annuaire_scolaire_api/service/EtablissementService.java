
package tn.itsfax.annuaire_scolaire_api.service;

import tn.itsfax.annuaire_scolaire_api.dto.response.EtablissementResponse;
import tn.itsfax.annuaire_scolaire_api.entity.Etablissement;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.DelegationRepository;
import tn.itsfax.annuaire_scolaire_api.repository.EtablissementRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.itsfax.annuaire_scolaire_api.repository.TypeEtablissementRepository;
import tn.itsfax.annuaire_scolaire_api.dto.request.EtablissementRequest;

import tn.itsfax.annuaire_scolaire_api.entity.Delegation;
import tn.itsfax.annuaire_scolaire_api.entity.TypeEtablissement;


@Service
@Transactional(readOnly = true)
public class EtablissementService {

    private final EtablissementRepository repository;

    private final AnnuaireMapper mapper;

    private final DelegationRepository  delegationRepository;
    private final TypeEtablissementRepository   typeEtablissementRepository;

    public EtablissementService(
            EtablissementRepository repository,
            AnnuaireMapper mapper, DelegationRepository delegationRepository, TypeEtablissementRepository typeEtablissementRepository) {
        this.repository = repository;
        this.mapper = mapper;
        this.delegationRepository = delegationRepository;
        this.typeEtablissementRepository = typeEtablissementRepository;
    }

    public Page<EtablissementResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public EtablissementResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Établissement introuvable : " + id));
    }

    public Page<EtablissementResponse> searchByNomAr(
            String nom, Pageable pageable) {
        return repository.findByNomArContaining(nom, pageable)
                .map(mapper::toResponse);
    }

    public Page<EtablissementResponse> searchByNomFr(
            String nom, Pageable pageable) {
        return repository.findByNomFrContainingIgnoreCase(nom, pageable)
                .map(mapper::toResponse);
    }

    public Page<EtablissementResponse> getByDelegation(
            Long delegationId, Pageable pageable) {
        return repository.findByDelegationId(delegationId, pageable)
                .map(mapper::toResponse);
    }

    public Page<EtablissementResponse> getByType(
            Long typeId, Pageable pageable) {
        return repository.findByTypeEtablissementId(typeId, pageable)
                .map(mapper::toResponse);
    }
    @Transactional
    public EtablissementResponse create(EtablissementRequest request) {

        if (request.codeSource() != null
                && !request.codeSource().isBlank()
                && repository.findByCodeSource(request.codeSource()).isPresent()) {

            throw new IllegalArgumentException(
                    "Un établissement avec ce code source existe déjà.");
        }

        TypeEtablissement type = typeEtablissementRepository
                .findById(request.typeEtablissementId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Type d'établissement introuvable : "
                                + request.typeEtablissementId()));

        Delegation delegation = null;

        if (request.delegationId() != null) {
            delegation = delegationRepository.findById(request.delegationId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Délégation introuvable : "
                                    + request.delegationId()));
        }

        Etablissement entity = new Etablissement();

        entity.setCodeSource(request.codeSource());
        entity.setNomAr(request.nomAr());
        entity.setNomFr(request.nomFr());
        entity.setAdresse(request.adresse());
        entity.setDelegation(delegation);
        entity.setTypeEtablissement(type);
        entity.setSourceDocumentId(request.sourceDocumentId());
        entity.setNoteSource(request.noteSource());
        entity.setActif(request.actif());

        Etablissement saved = repository.save(entity);

        return mapper.toResponse(saved);
    }


    @Transactional
    public EtablissementResponse update(Long id, EtablissementRequest request) {

        // 1. Vérifier que l'établissement existe
        Etablissement entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Établissement introuvable : " + id));

        // 2. Vérifier l'unicité du code source
        if (request.codeSource() != null
                && !request.codeSource().isBlank()) {

            repository.findByCodeSource(request.codeSource())
                    .filter(existing -> !existing.getId().equals(id))
                    .ifPresent(existing -> {
                        throw new IllegalArgumentException(
                                "Un établissement avec ce code source existe déjà.");
                    });
        }

        // 3. Vérifier le type d'établissement
        TypeEtablissement type = typeEtablissementRepository
                .findById(request.typeEtablissementId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Type d'établissement introuvable : "
                                + request.typeEtablissementId()));

        // 4. Vérifier la délégation si elle est renseignée
        Delegation delegation = null;

        if (request.delegationId() != null) {
            delegation = delegationRepository.findById(request.delegationId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Délégation introuvable : "
                                    + request.delegationId()));
        }

        // 5. Mettre à jour les informations
        entity.setCodeSource(request.codeSource());
        entity.setNomAr(request.nomAr());
        entity.setNomFr(request.nomFr());
        entity.setAdresse(request.adresse());
        entity.setDelegation(delegation);
        entity.setTypeEtablissement(type);
        entity.setSourceDocumentId(request.sourceDocumentId());
        entity.setNoteSource(request.noteSource());
        entity.setActif(request.actif());

        // 6. Enregistrer les modifications
        Etablissement updated = repository.save(entity);

        return mapper.toResponse(updated);
    }
    @Transactional
    public void delete(Long id) {

        Etablissement entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Établissement introuvable : " + id));

        entity.setActif(false);

        repository.save(entity);
    }
}
