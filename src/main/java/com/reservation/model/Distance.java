package com.reservation.model;

import jakarta.persistence.*;

@Entity
@Table(name = "distance")
public class Distance {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "from_location", length = 100)
    private int fromLocation;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "to_Hotel", nullable = false)
    private Hotel toHotel;
    
    @Column(name = "distance", nullable = false)
    private Integer distance;

    // Constructeurs
    public Distance() {}
    
    public Distance(int fromLocation, Hotel toHotel, Integer distance) {
        this.fromLocation = fromLocation;
        this.toHotel = toHotel;
        this.distance = distance;
    }

    // Getters et Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public int getFromLocation() { return fromLocation; }
    public void setFromLocation(int fromLocation) { this.fromLocation = fromLocation; }
    
    public Hotel getToHotel() { return toHotel; }
    public void setToHotel(Hotel toHotel) { this.toHotel = toHotel; }
    
    public Integer getDistance() { return distance; }
    public void setDistance(Integer distance) { this.distance = distance; }

    @Override
    public String toString() {
        return "Distance{" + fromLocation + " -> " + 
               (toHotel != null ? toHotel.getNom() : "N/A") + 
               " = " + distance + "km}";
    }
}