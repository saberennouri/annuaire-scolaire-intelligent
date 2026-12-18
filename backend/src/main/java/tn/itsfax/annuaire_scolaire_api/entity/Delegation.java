package tn.itsfax.annuaire_scolaire_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "delegation")
public class Delegation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "code", nullable = false,unique = true,length = 50)
    private String code;
    @Column(name = "nom_ar", nullable = false,length = 150)
    private String nomAr;
    @Column(name = "nom_fr",length = 150)
    private String nomFr;
    @Column(name = "actif",nullable = false)
    private Boolean actif;
    public Delegation() { }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNomAr() {
        return nomAr;
    }

    public void setNomAr(String nomAr) {
        this.nomAr = nomAr;
    }

    public String getNomFr() {
        return nomFr;
    }

    public void setNomFr(String nomFr) {
        this.nomFr = nomFr;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }
}
