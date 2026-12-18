
package tn.itsfax.annuaire_scolaire_api.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import tn.itsfax.annuaire_scolaire_api.dto.response.AffectationResponsableResponse;
import tn.itsfax.annuaire_scolaire_api.entity.*;
import tn.itsfax.annuaire_scolaire_api.exception.ResourceNotFoundException;
import tn.itsfax.annuaire_scolaire_api.mapper.AnnuaireMapper;
import tn.itsfax.annuaire_scolaire_api.repository.*;

import org.springframework.transaction.annotation.Transactional;
import tn.itsfax.annuaire_scolaire_api.dto.request.AffectationResponsableRequest;


@Service
@Transactional(readOnly = true)
public class AffectationResponsableService {

    private final AffectationResponsableRepository repository;
    private final AnnuaireMapper mapper;

    private final ResponsableRepository responsableRepository;
    private final RoleResponsableRepository roleResponsableRepository;
    private final EtablissementRepository etablissementRepository;
    private final InspectionRepository inspectionRepository;

    public AffectationResponsableService(
            AffectationResponsableRepository repository,
            AnnuaireMapper mapper,
            ResponsableRepository responsableRepository,
            RoleResponsableRepository roleResponsableRepository,
            EtablissementRepository etablissementRepository,
            InspectionRepository inspectionRepository) {

        this.repository = repository;
        this.mapper = mapper;
        this.responsableRepository = responsableRepository;
        this.roleResponsableRepository = roleResponsableRepository;
        this.etablissementRepository = etablissementRepository;
        this.inspectionRepository = inspectionRepository;
    }

    public Page<AffectationResponsableResponse> getAll(
            Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    public AffectationResponsableResponse getById(Long id) {
        return repository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Affectation introuvable : " + id));
    }

    public List<AffectationResponsableResponse> getByResponsableId(
            Long responsableId) {
        return repository.findByResponsableId(responsableId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<AffectationResponsableResponse> getByEtablissementId(
            Long etablissementId) {
        return repository.findByEtablissementId(etablissementId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public List<AffectationResponsableResponse> getByInspectionId(
            Long inspectionId) {
        return repository.findByInspectionId(inspectionId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
    @Transactional
    public AffectationResponsableResponse create(AffectationResponsableRequest request) {

        // 1. Vérifier que le responsable existe et est actif
        Responsable responsable = responsableRepository.findById(request.responsableId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Responsable introuvable : " + request.responsableId()));

        if (!Boolean.TRUE.equals(responsable.getActif())) {
            throw new IllegalArgumentException("Le responsable est désactivé.");
        }

        // 2. Vérifier que le rôle existe
        RoleResponsable role = roleResponsableRepository.findById(request.roleResponsableId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rôle introuvable : " + request.roleResponsableId()));

        // 3. Vérifier qu'une seule destination est renseignée
        boolean hasEtablissement = request.etablissementId() != null;
        boolean hasInspection = request.inspectionId() != null;

        if (hasEtablissement == hasInspection) {
            throw new IllegalArgumentException(
                    "Une affectation doit concerner exactement un établissement ou une inspection.");
        }

        // 4. Vérifier la cohérence des dates
        if (request.dateDebut() != null
                && request.dateFin() != null
                && request.dateFin().isBefore(request.dateDebut())) {
            throw new IllegalArgumentException(
                    "La date de fin doit être postérieure ou égale à la date de début.");
        }

        // 5. Créer l'affectation
        AffectationResponsable affectation = new AffectationResponsable();

        affectation.setResponsable(responsable);
        affectation.setRoleResponsable(role);
        affectation.setDateDebut(request.dateDebut());
        affectation.setDateFin(request.dateFin());
        affectation.setFonctionSource(request.fonctionSource());

        // 6. Charger et vérifier la destination
        if (hasEtablissement) {
            Etablissement etablissement = etablissementRepository
                    .findById(request.etablissementId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Établissement introuvable : " + request.etablissementId()));

            if (!Boolean.TRUE.equals(etablissement.getActif())) {
                throw new IllegalArgumentException("L'établissement est désactivé.");
            }

            affectation.setEtablissement(etablissement);

        } else {
            Inspection inspection = inspectionRepository
                    .findById(request.inspectionId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Inspection introuvable : " + request.inspectionId()));

            if (!Boolean.TRUE.equals(inspection.getActif())) {
                throw new IllegalArgumentException("L'inspection est désactivée.");
            }

            affectation.setInspection(inspection);
        }

        return mapper.toResponse(repository.save(affectation));
    }

    @Transactional
    public AffectationResponsableResponse update(
            Long id,
            AffectationResponsableRequest request) {

        // 1. Vérifier que l'affectation existe
        AffectationResponsable affectation = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Affectation introuvable : " + id));

        // 2. Vérifier que le responsable existe et est actif
        Responsable responsable = responsableRepository
                .findById(request.responsableId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Responsable introuvable : " + request.responsableId()));

        if (!Boolean.TRUE.equals(responsable.getActif())) {
            throw new IllegalArgumentException(
                    "Le responsable est désactivé.");
        }

        // 3. Vérifier que le rôle existe
        RoleResponsable role = roleResponsableRepository
                .findById(request.roleResponsableId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Rôle introuvable : " + request.roleResponsableId()));

        // 4. Vérifier qu'une seule destination est renseignée
        boolean hasEtablissement = request.etablissementId() != null;
        boolean hasInspection = request.inspectionId() != null;

        if (hasEtablissement == hasInspection) {
            throw new IllegalArgumentException(
                    "Une affectation doit concerner exactement un établissement ou une inspection.");
        }

        // 5. Vérifier la cohérence des dates
        if (request.dateDebut() != null
                && request.dateFin() != null
                && request.dateFin().isBefore(request.dateDebut())) {
            throw new IllegalArgumentException(
                    "La date de fin doit être postérieure ou égale à la date de début.");
        }

        // 6. Mettre à jour les informations
        affectation.setResponsable(responsable);
        affectation.setRoleResponsable(role);
        affectation.setDateDebut(request.dateDebut());
        affectation.setDateFin(request.dateFin());
        affectation.setFonctionSource(request.fonctionSource());

        // 7. Vérifier et mettre à jour la destination
        if (hasEtablissement) {

            Etablissement etablissement = etablissementRepository
                    .findById(request.etablissementId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Établissement introuvable : " + request.etablissementId()));

            if (!Boolean.TRUE.equals(etablissement.getActif())) {
                throw new IllegalArgumentException(
                        "L'établissement est désactivé.");
            }

            affectation.setEtablissement(etablissement);
            affectation.setInspection(null);

        } else {

            Inspection inspection = inspectionRepository
                    .findById(request.inspectionId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Inspection introuvable : " + request.inspectionId()));

            if (!Boolean.TRUE.equals(inspection.getActif())) {
                throw new IllegalArgumentException(
                        "L'inspection est désactivée.");
            }

            affectation.setInspection(inspection);
            affectation.setEtablissement(null);
        }

        return mapper.toResponse(repository.save(affectation));
    }


    @Transactional
    public AffectationResponsableResponse cloturer(
            Long id,
            LocalDate dateFin) {

        // 1. Vérifier l'existence de l'affectation
        AffectationResponsable affectation = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Affectation introuvable : " + id));

        // 2. Vérifier que la date est renseignée
        if (dateFin == null) {
            throw new IllegalArgumentException(
                    "La date de clôture est obligatoire.");
        }

        // 3. Vérifier que l'affectation n'est pas déjà clôturée
        if (affectation.getDateFin() != null) {
            throw new IllegalArgumentException(
                    "Cette affectation est déjà clôturée.");
        }

        // 4. Vérifier la cohérence des dates
        if (affectation.getDateDebut() != null
                && dateFin.isBefore(affectation.getDateDebut())) {
            throw new IllegalArgumentException(
                    "La date de clôture ne peut pas être antérieure à la date de début.");
        }

        // 5. Enregistrer la date de clôture
        affectation.setDateFin(dateFin);

        return mapper.toResponse(repository.save(affectation));
    }

}
