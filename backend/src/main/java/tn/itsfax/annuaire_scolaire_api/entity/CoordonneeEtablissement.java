
package tn.itsfax.annuaire_scolaire_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "coordonnee_etablissement")
public class CoordonneeEtablissement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "etablissement_id", nullable = false)
    private Etablissement etablissement;

    @Column(name = "type_coord", nullable = false, length = 30)
    private String typeCoord;

    @Column(name = "valeur", nullable = false, length = 255)
    private String valeur;

    @Column(name = "principale", nullable = false)
    private Boolean principale = false;

    @Column(name = "note", length = 255)
    private String note;

    public CoordonneeEtablissement() {
    }

    public Long getId() {
        return id;
    }

    public Etablissement getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(Etablissement etablissement) {
        this.etablissement = etablissement;
    }

    public String getTypeCoord() {
        return typeCoord;
    }

    public void setTypeCoord(String typeCoord) {
        this.typeCoord = typeCoord;
    }

    public String getValeur() {
        return valeur;
    }

    public void setValeur(String valeur) {
        this.valeur = valeur;
    }

    public Boolean getPrincipale() {
        return principale;
    }

    public void setPrincipale(Boolean principale) {
        this.principale = principale;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
