
package tn.itsfax.annuaire_scolaire_api.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "responsable")
public class Responsable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom_complet", nullable = false, length = 255)
    private String nomComplet;

    @Column(name = "nom_ar", length = 255)
    private String nomAr;

    @Column(name = "fonction_libre", length = 150)
    private String fonctionLibre;

    @Column(name = "actif", nullable = false)
    private Boolean actif;

    @Column(name = "created_at",
            nullable = false,
            insertable = false,
            updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at",
            nullable = false,
            insertable = false,
            updatable = false)
    private LocalDateTime updatedAt;

    public Responsable() {
    }

    public Long getId() {
        return id;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    public String getNomAr() {
        return nomAr;
    }

    public void setNomAr(String nomAr) {
        this.nomAr = nomAr;
    }

    public String getFonctionLibre() {
        return fonctionLibre;
    }

    public void setFonctionLibre(String fonctionLibre) {
        this.fonctionLibre = fonctionLibre;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
