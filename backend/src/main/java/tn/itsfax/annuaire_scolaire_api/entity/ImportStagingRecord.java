
package tn.itsfax.annuaire_scolaire_api.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "import_staging_record")
public class ImportStagingRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "import_batch_id", nullable = false)
    private ImportBatch importBatch;

    @Column(name = "source_record_key", length = 150)
    private String sourceRecordKey;

    @Column(name = "donnees_brutes", nullable = false, columnDefinition = "LONGTEXT")
    private String donneesBrutes;

    @Column(name = "statut", nullable = false, length = 30)
    private String statut = "PENDING";

    @Column(name = "message_erreur", columnDefinition = "TEXT")
    private String messageErreur;

    @Column(
            name = "created_at",
            nullable = false,
            insertable = false,
            updatable = false
    )
    private LocalDateTime createdAt;

    public ImportStagingRecord() {
    }

    public Long getId() {
        return id;
    }

    public ImportBatch getImportBatch() {
        return importBatch;
    }

    public void setImportBatch(ImportBatch importBatch) {
        this.importBatch = importBatch;
    }

    public String getSourceRecordKey() {
        return sourceRecordKey;
    }

    public void setSourceRecordKey(String sourceRecordKey) {
        this.sourceRecordKey = sourceRecordKey;
    }

    public String getDonneesBrutes() {
        return donneesBrutes;
    }

    public void setDonneesBrutes(String donneesBrutes) {
        this.donneesBrutes = donneesBrutes;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getMessageErreur() {
        return messageErreur;
    }

    public void setMessageErreur(String messageErreur) {
        this.messageErreur = messageErreur;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
