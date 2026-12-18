
package tn.itsfax.annuaire_scolaire_api.service;

import tn.itsfax.annuaire_scolaire_api.dto.response.InspectionResponse;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.InspectionRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.itsfax.annuaire_scolaire_api.dto.request.InspectionRequest;
import tn.itsfax.annuaire_scolaire_api.entity.Inspection;
import tn.itsfax.annuaire_scolaire_api.entity.Delegation;
import tn.itsfax.annuaire_scolaire_api.repository.DelegationRepository;
import tn.itsfax.annuaire_scolaire_api.dto.response.InspectionResponse;
@Service
@Transactional(readOnly = true)
public class InspectionService {

    private final InspectionRepository repository;
    private final DelegationRepository delegationRepository;
    private final AnnuaireMapper mapper;

    public InspectionService(
            InspectionRepository repository, DelegationRepository delegationRepository,
            AnnuaireMapper mapper) {
        this.repository = repository;
        this.delegationRepository = delegationRepository;
        this.mapper = mapper;
    }

    public Page<InspectionResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toResponse);
    }

    public InspectionResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inspection introuvable : " + id));
    }

    public Page<InspectionResponse> searchByNomAr(
            String nom, Pageable pageable) {
        return repository.findByNomArContaining(nom, pageable)
                .map(mapper::toResponse);
    }

    public Page<InspectionResponse> getByDelegation(
            Long delegationId, Pageable pageable) {
        return repository.findByDelegationId(delegationId, pageable)
                .map(mapper::toResponse);
    }
    @Transactional
    public InspectionResponse create(InspectionRequest request) {

        // 1. Vérifier l'unicité du code source
        if (request.codeSource() != null
                && !request.codeSource().isBlank()
                && repository.existsByCodeSource(request.codeSource())) {

            throw new IllegalArgumentException(
                    "Ce code source existe déjà : " + request.codeSource());
        }

        // 2. Créer l'entité
        Inspection inspection = new Inspection();

        inspection.setCodeSource(request.codeSource());
        inspection.setNomAr(request.nomAr());
        inspection.setNomFr(request.nomFr());
        inspection.setAdresse(request.adresse());
        inspection.setSourceDocumentId(request.sourceDocumentId());
        inspection.setNoteSource(request.noteSource());
        inspection.setActif(request.actif());

        // 3. Vérifier et associer la délégation si renseignée
        if (request.delegationId() != null) {

            Delegation delegation = delegationRepository
                    .findById(request.delegationId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Délégation introuvable : " + request.delegationId()));

            inspection.setDelegation(delegation);
        }

        // 4. Enregistrer et retourner
        Inspection saved = repository.save(inspection);

        return mapper.toResponse(saved);
    }
    @Transactional
    public void deactivate(Long id) {

        Inspection inspection = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Inspection introuvable : " + id));

        inspection.setActif(false);

        repository.save(inspection);
    }
}
