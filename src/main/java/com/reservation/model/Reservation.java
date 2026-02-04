package com.reservation.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Reservation")
public class Reservation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "nom", nullable = false, length = 50)
    private String nom;
    
    @Column(name = "prenom", nullable = false, length = 50)
    private String prenom;
    
    @Column(name = "nb_passager", nullable = false)
    private Integer nbPassager;
    
    @Column(name = "date_et_heure_arrivee", nullable = false)
    private LocalDateTime dateEtHeureArrivee;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_Hotel", nullable = false)
    private Hotel hotel;
    
    @OneToMany(mappedBy = "reservation", fetch = FetchType.LAZY)
    private List<VehiculePris> vehiculesPris;

    // Constructeurs
    public Reservation() {}
    
    public Reservation(String nom, String prenom, Integer nbPassager, 
                       LocalDateTime dateEtHeureArrivee, Hotel hotel) {
        this.nom = nom;
        this.prenom = prenom;
        this.nbPassager = nbPassager;
        this.dateEtHeureArrivee = dateEtHeureArrivee;
        this.hotel = hotel;
    }

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    
    public Integer getNbPassager() { return nbPassager; }
    public void setNbPassager(Integer nbPassager) { this.nbPassager = nbPassager; }
    
    public LocalDateTime getDateEtHeureArrivee() { return dateEtHeureArrivee; }
    public void setDateEtHeureArrivee(LocalDateTime dateEtHeureArrivee) { 
        this.dateEtHeureArrivee = dateEtHeureArrivee; 
    }
    
    public Hotel getHotel() { return hotel; }
    public void setHotel(Hotel hotel) { this.hotel = hotel; }
    
    public List<VehiculePris> getVehiculesPris() { return vehiculesPris; }
    public void setVehiculesPris(List<VehiculePris> vehiculesPris) { 
        this.vehiculesPris = vehiculesPris; 
    }

    public String getNomComplet() {
        return prenom + " " + nom;
    }

    @Override
    public String toString() {
        return "Reservation{id=" + id + ", client='" + getNomComplet() + 
               "', passagers=" + nbPassager + ", arrivée=" + dateEtHeureArrivee + 
               ", hotel=" + (hotel != null ? hotel.getNom() : "N/A") + "}";
    }
}