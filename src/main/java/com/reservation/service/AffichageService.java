package com.reservation.service;

import com.reservation.DTOs.ResultatTrajet;
import com.reservation.repository.HotelRepository;
import com.reservation.repository.ReservationRepository;
import com.reservation.repository.VehiculeRepository;
import com.reservation.repository.VehiculePrisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AffichageService {
    
    @Autowired
    private HotelRepository hotelRepository;
    
    @Autowired
    private VehiculeRepository vehiculeRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private VehiculePrisRepository vehiculePrisRepository;
    
    public void afficherTitreApplication() {
        System.out.println("\n" + "╔═══════════════════════════════════════════════════════════════════╗");
        System.out.println("║      SYSTÈME DE RÉSERVATION DE VÉHICULES - AÉROPORT TNR          ║");
        System.out.println("║                                                                   ║");
        System.out.println("║  ⏰  Temps d'attente max: 30 minutes                              ║");
        System.out.println("║  🚗 Vitesse moyenne: 20 km/h                                      ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════════╝\n");
    }
    
    public void afficherResumeHotels() {
        System.out.println("\n🏨 HÔTELS DISPONIBLES:");
        System.out.println("─".repeat(50));
        hotelRepository.findAllOrderByDistance().forEach(h ->
            System.out.println(String.format("   • %s - %s (%d km de TNR)",
                    h.getNom(), h.getLieu(), h.getDistanceDuAeroport()))
        );
    }
    
    public void afficherResumeVehicules() {
        System.out.println("\n🚐 VÉHICULES DISPONIBLES:");
        System.out.println("─".repeat(50));
        vehiculeRepository.findAllOrderByPriority().forEach(v -> {
            long trajets = vehiculePrisRepository.countByVehiculeId(v.getId());
            System.out.println(String.format("   • N°%d: %d places, %s, %d trajets",
                    v.getNumero(), v.getNbPlace(), v.getCarburantNom(), trajets));
        });
    }
    
    public void afficherResumeReservations() {
        System.out.println("\n📋 RÉSERVATIONS:");
        System.out.println("─".repeat(50));
        reservationRepository.findAllByOrderByDateEtHeureArrivee().forEach(r ->
            System.out.println(String.format("   • %s (%d pers.) → %s [%s]",
                    r.getNomComplet(), r.getNbPassager(), 
                    r.getHotel().getNom(), r.getDateEtHeureArrivee()))
        );
    }
    
    public void afficherStatistiques(List<ResultatTrajet> resultats) {
        System.out.println("\n" + "█".repeat(65));
        System.out.println("                   STATISTIQUES GLOBALES");
        System.out.println("█".repeat(65));
        
        if (resultats.isEmpty()) {
            System.out.println("   Aucun trajet effectué.");
            return;
        }
        
        int totalDistance = resultats.stream().mapToInt(ResultatTrajet::getDistanceTotale).sum();
        double totalTemps = resultats.stream().mapToDouble(ResultatTrajet::getTempsTotalMinutes).sum();
        int totalPassagers = resultats.stream().mapToInt(ResultatTrajet::getTotalPassagers).sum();
        
        System.out.println("   📊 Nombre de trajets: " + resultats.size());
        System.out.println("   👥 Passagers transportés: " + totalPassagers);
        System.out.println("   📏 Distance totale: " + totalDistance + " km");
        System.out.println(String.format("   ⏱️  Temps total: %.1f min (%.1f h)", totalTemps, totalTemps / 60));
        System.out.println(String.format("   📈 Distance moyenne/trajet: %.1f km", 
                (double) totalDistance / resultats.size()));
    }
}