package com.reservation.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "Hotel")
public class Hotel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "nom", nullable = false, length = 50)
    private String nom;
    
    @Column(name = "distance_du_aeroport", nullable = false)
    private Integer distanceDuAeroport;
    
    @Column(name = "lieu", nullable = false, length = 100)
    private String lieu;
    
    @OneToMany(mappedBy = "hotel", fetch = FetchType.LAZY)
    private List<Reservation> reservations;
    
    @OneToMany(mappedBy = "toHotel", fetch = FetchType.LAZY)
    private List<Distance> distances;

    // Constructeurs
    public Hotel() {}
    
    public Hotel(String nom, Integer distanceDuAeroport, String lieu) {
        this.nom = nom;
        this.distanceDuAeroport = distanceDuAeroport;
        this.lieu = lieu;
    }

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public Integer getDistanceDuAeroport() { return distanceDuAeroport; }
    public void setDistanceDuAeroport(Integer distanceDuAeroport) { 
        this.distanceDuAeroport = distanceDuAeroport; 
    }
    
    public String getLieu() { return lieu; }
    public void setLieu(String lieu) { this.lieu = lieu; }
    
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { 
        this.reservations = reservations; 
    }
    
    public List<Distance> getDistances() { return distances; }
    public void setDistances(List<Distance> distances) { 
        this.distances = distances; 
    }

    @Override
    public String toString() {
        return "Hotel{id=" + id + ", nom='" + nom + "', lieu='" + lieu + 
               "', distance=" + distanceDuAeroport + "km}";
    }
}