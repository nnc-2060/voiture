package com.reservation.service;

import com.reservation.model.Hotel;
import com.reservation.model.Reservation;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CheminService {
    
    private static final double VITESSE_MOYENNE_KMH = 20.0;
    
    public List<Hotel> calculerCheminOptimal(List<Reservation> reservations) {
        Set<Hotel> hotelsUniques = reservations.stream()
                .map(Reservation::getHotel)
                .collect(Collectors.toSet());
        
        List<Hotel> hotelsAVisiter = new ArrayList<>(hotelsUniques);
        List<Hotel> chemin = new ArrayList<>();
        
        if (hotelsAVisiter.isEmpty()) return chemin;
        
        Hotel courant = trouverHotelLePlusProcheDeTNR(hotelsAVisiter);
        chemin.add(courant);
        hotelsAVisiter.remove(courant);
        
        while (!hotelsAVisiter.isEmpty()) {
            Hotel plusProche = trouverHotelLePlusProche(courant, hotelsAVisiter);
            chemin.add(plusProche);
            hotelsAVisiter.remove(plusProche);
            courant = plusProche;
        }
        
        return chemin;
    }
    
    private Hotel trouverHotelLePlusProcheDeTNR(List<Hotel> hotels) {
        return hotels.stream()
                .min(Comparator.comparingInt(Hotel::getDistanceDuAeroport))
                .orElse(null);
    }
    
    private Hotel trouverHotelLePlusProche(Hotel actuel, List<Hotel> hotels) {
        return hotels.stream()
                .min(Comparator.comparingInt(h -> calculerDistanceEntreHotels(actuel, h)))
                .orElse(null);
    }
    
    private int calculerDistanceEntreHotels(Hotel h1, Hotel h2) {
        return Math.abs(h1.getDistanceDuAeroport() - h2.getDistanceDuAeroport());
    }
    
    public int calculerDistanceLivraison(List<Hotel> chemin) {
        if (chemin.isEmpty()) return 0;
        
        int distance = 0;
        distance += chemin.get(0).getDistanceDuAeroport();
        
        for (int i = 0; i < chemin.size() - 1; i++) {
            distance += calculerDistanceEntreHotels(chemin.get(i), chemin.get(i + 1));
        }
        
        return distance;
    }
    
    public int calculerDistanceRetour(List<Hotel> chemin) {
        if (chemin.isEmpty()) return 0;
        return chemin.get(chemin.size() - 1).getDistanceDuAeroport();
    }
    
    public int calculerDistanceTotale(List<Hotel> chemin) {
        return calculerDistanceLivraison(chemin) + calculerDistanceRetour(chemin);
    }
    
    public double convertirDistanceEnTemps(int distanceKm) {
        return (distanceKm / VITESSE_MOYENNE_KMH) * 60;
    }
    
    public double getVitesseMoyenneKmh() {
        return VITESSE_MOYENNE_KMH;
    }
}