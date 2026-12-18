
package tn.itsfax.annuaire_scolaire_api.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "import_batch")
public class ImportBatch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_document_id")
    private SourceDocument sourceDocument;

    @Column(name = "nom_import", nullable = false, length = 255)
    private String nomImport;

    @Column(name = "statut", nullable = false, length = 30)
    private String statut = "PENDING";

    @Column(name = "nombre_lus", nullable = false)
    private Integer nombreLus = 0;

    @Column(name = "nombre_importes", nullable = false)
    private Integer nombreImportes = 0;

    @Column(name = "nombre_erreurs", nullable = false)
    private Integer nombreErreurs = 0;

    @Column(name = "message_erreur", columnDefinition = "TEXT")
    private String messageErreur;

    @Column(name = "started_at")
    private LocalDateTime startedAt;

    @Column(name = "finished_at")
    private LocalDateTime finishedAt;

    @Column(
            name = "created_at",
            nullable = false,
            insertable = false,
            updatable = false
    )
    private LocalDateTime createdAt;

    public ImportBatch() {
    }

    public Long getId() {
        return id;
    }

    public SourceDocument getSourceDocument() {
        return sourceDocument;
    }

    public void setSourceDocument(SourceDocument sourceDocument) {
        this.sourceDocument = sourceDocument;
    }

    public String getNomImport() {
        return nomImport;
    }

    public void setNomImport(String nomImport) {
        this.nomImport = nomImport;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Integer getNombreLus() {
        return nombreLus;
    }

    public void setNombreLus(Integer nombreLus) {
        this.nombreLus = nombreLus;
    }

    public Integer getNombreImportes() {
        return nombreImportes;
    }

    public void setNombreImportes(Integer nombreImportes) {
        this.nombreImportes = nombreImportes;
    }

    public Integer getNombreErreurs() {
        return nombreErreurs;
    }

    public void setNombreErreurs(Integer nombreErreurs) {
        this.nombreErreurs = nombreErreurs;
    }

    public String getMessageErreur() {
        return messageErreur;
    }

    public void setMessageErreur(String messageErreur) {
        this.messageErreur = messageErreur;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getFinishedAt() {
        return finishedAt;
    }

    public void setFinishedAt(LocalDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
