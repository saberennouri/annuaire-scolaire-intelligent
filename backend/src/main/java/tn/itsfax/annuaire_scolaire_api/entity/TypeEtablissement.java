
package tn.itsfax.annuaire_scolaire_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "type_etablissement")
public class TypeEtablissement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "libelle_fr", nullable = false, length = 150)
    private String libelleFr;

    @Column(name = "libelle_ar", length = 150)
    private String libelleAr;

    public TypeEtablissement() {
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelleFr() {
        return libelleFr;
    }

    public void setLibelleFr(String libelleFr) {
        this.libelleFr = libelleFr;
    }

    public String getLibelleAr() {
        return libelleAr;
    }

    public void setLibelleAr(String libelleAr) {
        this.libelleAr = libelleAr;
    }
}
