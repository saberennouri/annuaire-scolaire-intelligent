
package tn.itsfax.annuaire_scolaire_api.mapper;

import org.springframework.stereotype.Component;

import tn.itsfax.annuaire_scolaire_api.entity.*;
import tn.itsfax.annuaire_scolaire_api.dto.response.*;

@Component
public class AnnuaireMapper {

    public DelegationResponse toResponse(Delegation entity) {
        return new DelegationResponse(
                entity.getId(),
                entity.getCode(),
                entity.getNomAr(),
                entity.getNomFr(),
                entity.getActif()
        );
    }

    public TypeEtablissementResponse toResponse(TypeEtablissement entity) {
        return new TypeEtablissementResponse(
                entity.getId(),
                entity.getCode(),
                entity.getLibelleFr(),
                entity.getLibelleAr()
        );
    }

    public EtablissementResponse toResponse(Etablissement entity) {
        return new EtablissementResponse(
                entity.getId(),
                entity.getCodeSource(),
                entity.getNomAr(),
                entity.getNomFr(),
                entity.getAdresse(),
                entity.getDelegation() != null
                        ? entity.getDelegation().getId() : null,
                entity.getDelegation() != null
                        ? entity.getDelegation().getNomFr() : null,
                entity.getTypeEtablissement().getId(),
                entity.getTypeEtablissement().getLibelleFr(),
                entity.getActif()
        );
    }

    public InspectionResponse toResponse(Inspection entity) {
        return new InspectionResponse(
                entity.getId(),
                entity.getCodeSource(),
                entity.getNomAr(),
                entity.getNomFr(),
                entity.getAdresse(),
                entity.getDelegation() != null
                        ? entity.getDelegation().getId() : null,
                entity.getDelegation() != null
                        ? entity.getDelegation().getNomFr() : null,
                entity.getActif()
        );
    }

    public ResponsableResponse toResponse(Responsable entity) {
        return new ResponsableResponse(
                entity.getId(),
                entity.getNomComplet(),
                entity.getNomAr(),
                entity.getFonctionLibre(),
                entity.getActif()
        );
    }

    public SourceDocumentResponse toResponse(SourceDocument entity) {
        return new SourceDocumentResponse(
                entity.getId(),
                entity.getNomFichier(),
                entity.getTypeDocument(),
                entity.getDateDocument(),
                entity.getDescription(),
                entity.getCreatedAt()
        );
    }

    public ImportBatchResponse toResponse(ImportBatch entity) {
        return new ImportBatchResponse(
                entity.getId(),
                entity.getSourceDocument()!=null?entity.getSourceDocument().getId(): null,
                entity.getNomImport(),
                entity.getStatut(),
                entity.getNombreLus(),
                entity.getNombreImportes(),
                entity.getNombreErreurs(),
                entity.getMessageErreur(),
                entity.getStartedAt(),
                entity.getFinishedAt(),
                entity.getCreatedAt()
        );
    }
    public ImportStagingRecordResponse toResponse(ImportStagingRecord entity) {
        return new ImportStagingRecordResponse(
                entity.getId(),
                entity.getImportBatch().getId(),
                entity.getSourceRecordKey(),
                entity.getDonneesBrutes(),
                entity.getStatut(),
                entity.getMessageErreur(),
                entity.getCreatedAt()
        );
    }


    public RoleResponsableResponse toResponse(RoleResponsable entity) {
        return new RoleResponsableResponse(
                entity.getId(),
                entity.getCode(),
                entity.getLibelleFr(),
                entity.getLibelleAr()
        );
    }

    public AffectationResponsableResponse toResponse(
            AffectationResponsable entity) {

        return new AffectationResponsableResponse(
                entity.getId(),

                entity.getResponsable() != null
                        ? entity.getResponsable().getId() : null,

                entity.getResponsable() != null
                        ? entity.getResponsable().getNomComplet() : null,

                entity.getRoleResponsable().getId(),
                entity.getRoleResponsable().getCode(),
                entity.getRoleResponsable().getLibelleFr(),

                entity.getEtablissement() != null
                        ? entity.getEtablissement().getId() : null,

                entity.getEtablissement() != null
                        ? (entity.getEtablissement().getNomFr() != null
                        ? entity.getEtablissement().getNomFr()
                        : entity.getEtablissement().getNomAr())
                        : null,

                entity.getInspection() != null
                        ? entity.getInspection().getId() : null,

                entity.getInspection() != null
                        ? (entity.getInspection().getNomFr() != null
                        ? entity.getInspection().getNomFr()
                        : entity.getInspection().getNomAr())
                        : null,

                entity.getDateDebut(),
                entity.getDateFin(),
                entity.getFonctionSource()
        );
    }

    public CoordonneeResponsableResponse toResponse(
            CoordonneeResponsable entity) {

        return new CoordonneeResponsableResponse(
                entity.getId(),
                entity.getResponsable().getId(),
                entity.getTypeCoord(),
                entity.getValeur(),
                entity.getPrincipale(),
                entity.getNote()
        );
    }

    public CoordonneeEtablissementResponse toResponse(
            CoordonneeEtablissement entity) {

        return new CoordonneeEtablissementResponse(
                entity.getId(),
                entity.getEtablissement().getId(),
                entity.getTypeCoord(),
                entity.getValeur(),
                entity.getPrincipale(),
                entity.getNote()
        );
    }

}
