package com.reservation.DTOs;

import com.reservation.model.*;

public class VehiculeScore implements Comparable<VehiculeScore> {
    
    private Vehicule vehicule;
    private int placesRestantes;
    private long nombreTrajets;
    private boolean isGasoil;
    
    public VehiculeScore(Vehicule vehicule, int placesRestantes, 
                         long nombreTrajets, boolean isGasoil) {
        this.vehicule = vehicule;
        this.placesRestantes = placesRestantes;
        this.nombreTrajets = nombreTrajets;
        this.isGasoil = isGasoil;
    }

    @Override
    public int compareTo(VehiculeScore other) {
        // Priorité 1: places minimum >= passagers (déjà filtré avant)
        
        // Priorité 2: minimum trajets
        if (this.nombreTrajets != other.nombreTrajets) {
            return Long.compare(this.nombreTrajets, other.nombreTrajets);
        }
        
        // Priorité 3: gasoil préféré
        if (this.isGasoil != other.isGasoil) {
            return this.isGasoil ? -1 : 1;
        }
        
        // Priorité 4: places restantes minimum
        if (this.placesRestantes != other.placesRestantes) {
            return Integer.compare(this.placesRestantes, other.placesRestantes);
        }
        
        // Priorité 5: égalité totale (random sera géré ailleurs)
        return 0;
    }

    // Getters
    public Vehicule getVehicule() { return vehicule; }
    public int getPlacesRestantes() { return placesRestantes; }
    public long getNombreTrajets() { return nombreTrajets; }
    public boolean isGasoil() { return isGasoil; }

    @Override
    public String toString() {
        return String.format("VehiculeScore{N°%d, restantes=%d, trajets=%d, gasoil=%s}",
                vehicule.getNumero(), placesRestantes, nombreTrajets, isGasoil);
    }
}