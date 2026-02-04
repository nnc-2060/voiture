package com.reservation.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Chemin_Vehicule")
public class CheminVehicule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_Vehicule", nullable = false)
    private Vehicule vehicule;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_Vehicule_pris", nullable = false)
    private VehiculePris vehiculePris;
    
    @Column(name = "ordre")
    private Integer ordre;

    // Constructeurs
    public CheminVehicule() {}
    
    public CheminVehicule(Vehicule vehicule, VehiculePris vehiculePris, Integer ordre) {
        this.vehicule = vehicule;
        this.vehiculePris = vehiculePris;
        this.ordre = ordre;
    }

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }
    
    public VehiculePris getVehiculePris() { return vehiculePris; }
    public void setVehiculePris(VehiculePris vehiculePris) { this.vehiculePris = vehiculePris; }
    
    public Integer getOrdre() { return ordre; }
    public void setOrdre(Integer ordre) { this.ordre = ordre; }

    @Override
    public String toString() {
        return "CheminVehicule{id=" + id + 
               ", vehicule=" + (vehicule != null ? vehicule.getNumero() : "N/A") +
               ", ordre=" + ordre + "}";
    }
}