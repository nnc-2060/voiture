package com.reservation.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "Vehicule")
public class Vehicule {
    
    public static final int CARBURANT_GASOIL = 1;
    public static final int CARBURANT_PETROL = 2;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "numero", nullable = false)
    private Integer numero;
    
    @Column(name = "nb_place", nullable = false)
    private Integer nbPlace;
    
    @Column(name = "carburant", nullable = false)
    private Integer carburant;
    
    @OneToMany(mappedBy = "vehicule", fetch = FetchType.LAZY)
    private List<VehiculePris> vehiculesPris;
    
    @OneToMany(mappedBy = "vehicule", fetch = FetchType.LAZY)
    private List<CheminVehicule> chemins;

    // Constructeurs
    public Vehicule() {}
    
    public Vehicule(Integer numero, Integer nbPlace, Integer carburant) {
        this.numero = numero;
        this.nbPlace = nbPlace;
        this.carburant = carburant;
    }

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }
    
    public Integer getNbPlace() { return nbPlace; }
    public void setNbPlace(Integer nbPlace) { this.nbPlace = nbPlace; }
    
    public Integer getCarburant() { return carburant; }
    public void setCarburant(Integer carburant) { this.carburant = carburant; }
    
    public List<VehiculePris> getVehiculesPris() { return vehiculesPris; }
    public void setVehiculesPris(List<VehiculePris> vehiculesPris) { 
        this.vehiculesPris = vehiculesPris; 
    }
    
    public List<CheminVehicule> getChemins() { return chemins; }
    public void setChemins(List<CheminVehicule> chemins) { this.chemins = chemins; }

    public boolean isGasoil() {
        return carburant == CARBURANT_GASOIL;
    }
    
    public String getCarburantNom() {
        return carburant == CARBURANT_GASOIL ? "Gasoil" : "Petrol";
    }

    @Override
    public String toString() {
        return "Vehicule{id=" + id + ", numero=" + numero + ", places=" + nbPlace + 
               ", carburant=" + getCarburantNom() + "}";
    }
}