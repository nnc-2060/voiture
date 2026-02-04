package com.reservation.DTOs;

import com.reservation.model.*;

import java.time.LocalDateTime;
import java.util.List;

public class ResultatTrajet {
    
    private Vehicule vehicule;
    private List<Reservation> reservations;
    private List<Hotel> cheminOptimal;
    private int distanceTotale;
    private double tempsLivraisonMinutes;
    private double tempsRetourMinutes;
    private LocalDateTime heureDepart;
    private LocalDateTime heureRetourEstimee;
    
    public ResultatTrajet(Vehicule vehicule, List<Reservation> reservations,
                          List<Hotel> cheminOptimal, int distanceTotale,
                          double tempsLivraisonMinutes, double tempsRetourMinutes,
                          LocalDateTime heureDepart) {
        this.vehicule = vehicule;
        this.reservations = reservations;
        this.cheminOptimal = cheminOptimal;
        this.distanceTotale = distanceTotale;
        this.tempsLivraisonMinutes = tempsLivraisonMinutes;
        this.tempsRetourMinutes = tempsRetourMinutes;
        this.heureDepart = heureDepart;
        this.heureRetourEstimee = heureDepart.plusMinutes((long) getTempsTotalMinutes());
    }

    public double getTempsTotalMinutes() {
        return tempsLivraisonMinutes + tempsRetourMinutes;
    }
    
    public int getTotalPassagers() {
        return reservations.stream()
                .mapToInt(Reservation::getNbPassager)
                .sum();
    }

    // Getters et Setters
    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }
    
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
    
    public List<Hotel> getCheminOptimal() { return cheminOptimal; }
    public void setCheminOptimal(List<Hotel> cheminOptimal) { this.cheminOptimal = cheminOptimal; }
    
    public int getDistanceTotale() { return distanceTotale; }
    public void setDistanceTotale(int distanceTotale) { this.distanceTotale = distanceTotale; }
    
    public double getTempsLivraisonMinutes() { return tempsLivraisonMinutes; }
    public void setTempsLivraisonMinutes(double tempsLivraisonMinutes) { 
        this.tempsLivraisonMinutes = tempsLivraisonMinutes; 
    }
    
    public double getTempsRetourMinutes() { return tempsRetourMinutes; }
    public void setTempsRetourMinutes(double tempsRetourMinutes) { 
        this.tempsRetourMinutes = tempsRetourMinutes; 
    }
    
    public LocalDateTime getHeureDepart() { return heureDepart; }
    public LocalDateTime getHeureRetourEstimee() { return heureRetourEstimee; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════════════════════════════╗\n");
        sb.append("║                    RÉSULTAT DU TRAJET                        ║\n");
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ 🚐 Véhicule: N°%d (%d places, %s)%s║\n", 
                vehicule.getNumero(), vehicule.getNbPlace(), 
                vehicule.getCarburantNom(),
                " ".repeat(Math.max(0, 25 - vehicule.getCarburantNom().length()))));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append("║ 👥 Passagers:                                                ║\n");
        
        for (Reservation r : reservations) {
            String line = String.format("   • %s (%d pers.) → %s", 
                    r.getNomComplet(), r.getNbPassager(), r.getHotel().getNom());
            sb.append(String.format("║%s%s║\n", line, " ".repeat(Math.max(0, 63 - line.length()))));
        }
        
        sb.append(String.format("║   Total: %d passagers%s║\n", 
                getTotalPassagers(), " ".repeat(42)));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append("║ 🗺️  Chemin optimal:                                          ║\n");
        
        StringBuilder cheminStr = new StringBuilder("   TNR");
        for (Hotel h : cheminOptimal) {
            cheminStr.append(" → ").append(h.getNom());
        }
        cheminStr.append(" → TNR");
        sb.append(String.format("║%s%s║\n", cheminStr, 
                " ".repeat(Math.max(0, 63 - cheminStr.length()))));
        
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ 📏 Distance totale: %d km%s║\n", 
                distanceTotale, " ".repeat(Math.max(0, 38 - String.valueOf(distanceTotale).length()))));
        sb.append(String.format("║ ⏱️  Temps livraison: %.1f min%s║\n", 
                tempsLivraisonMinutes, " ".repeat(Math.max(0, 33 - String.format("%.1f", tempsLivraisonMinutes).length()))));
        sb.append(String.format("║ 🔄 Temps retour: %.1f min%s║\n", 
                tempsRetourMinutes, " ".repeat(Math.max(0, 37 - String.format("%.1f", tempsRetourMinutes).length()))));
        sb.append(String.format("║ ⏰ Temps total: %.1f min%s║\n", 
                getTempsTotalMinutes(), " ".repeat(Math.max(0, 38 - String.format("%.1f", getTempsTotalMinutes()).length()))));
        sb.append("╠══════════════════════════════════════════════════════════════╣\n");
        sb.append(String.format("║ 🕐 Départ: %s%s║\n", 
                heureDepart, " ".repeat(Math.max(0, 44 - heureDepart.toString().length()))));
        sb.append(String.format("║ 🕐 Retour estimé: %s%s║\n", 
                heureRetourEstimee, " ".repeat(Math.max(0, 37 - heureRetourEstimee.toString().length()))));
        sb.append("╚══════════════════════════════════════════════════════════════╝");
        
        return sb.toString();
    }
}