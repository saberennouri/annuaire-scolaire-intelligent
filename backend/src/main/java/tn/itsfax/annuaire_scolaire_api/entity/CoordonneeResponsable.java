
package tn.itsfax.annuaire_scolaire_api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "coordonnee_responsable")
public class CoordonneeResponsable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "responsable_id", nullable = false)
    private Responsable responsable;

    @Column(name = "type_coord", nullable = false, length = 30)
    private String typeCoord;

    @Column(name = "valeur", nullable = false, length = 255)
    private String valeur;

    @Column(name = "principale", nullable = false)
    private Boolean principale = false;

    @Column(name = "note", length = 255)
    private String note;

    public CoordonneeResponsable() {
    }

    public Long getId() {
        return id;
    }

    public Responsable getResponsable() {
        return responsable;
    }

    public void setResponsable(Responsable responsable) {
        this.responsable = responsable;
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
