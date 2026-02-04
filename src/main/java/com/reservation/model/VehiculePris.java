package com.reservation.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Vehicule_pris")
public class VehiculePris {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_reservation", nullable = false)
    private Reservation reservation;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_Vehicule", nullable = false)
    private Vehicule vehicule;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_distance", nullable = false)
    private Distance distance;
    
    @Column(name = "date_pris")
    private LocalDateTime datePris;

    // Constructeurs
    public VehiculePris() {}
    
    public VehiculePris(Reservation reservation, Vehicule vehicule, 
                        Distance distance, LocalDateTime datePris) {
        this.reservation = reservation;
        this.vehicule = vehicule;
        this.distance = distance;
        this.datePris = datePris;
    }

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public Reservation getReservation() { return reservation; }
    public void setReservation(Reservation reservation) { this.reservation = reservation; }
    
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }
    
    public Distance getDistance() { return distance; }
    public void setDistance(Distance distance) { this.distance = distance; }
    
    public LocalDateTime getDatePris() { return datePris; }
    public void setDatePris(LocalDateTime datePris) { this.datePris = datePris; }

    @Override
    public String toString() {
        return "VehiculePris{id=" + id + 
               ", vehicule=" + (vehicule != null ? vehicule.getNumero() : "N/A") +
               ", reservation=" + (reservation != null ? reservation.getNomComplet() : "N/A") +
               ", date=" + datePris + "}";
    }
}