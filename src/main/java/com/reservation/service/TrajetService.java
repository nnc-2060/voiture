package com.reservation.service;

import com.reservation.DTOs.ResultatTrajet;
import com.reservation.model.*;
import com.reservation.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class TrajetService {
    
    @Autowired
    private GroupementService groupementService;
    
    @Autowired
    private VehiculeService vehiculeService;
    
    @Autowired
    private CheminService cheminService;
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private DistanceRepository distanceRepository;
    
    @Autowired
    private VehiculePrisRepository vehiculePrisRepository;
    
    @Autowired
    private CheminVehiculeRepository cheminVehiculeRepository;
    
    public ResultatTrajet traiterGroupeReservations(List<Reservation> reservations,
                                                     LocalDateTime dateHeure) {
        System.out.println("\n" + "═".repeat(65));
        System.out.println("           TRAITEMENT D'UN GROUPE DE RÉSERVATIONS");
        System.out.println("═".repeat(65));
        
        int totalPassagers = reservations.stream()
                .mapToInt(Reservation::getNbPassager)
                .sum();
        
        System.out.println("📅 Date/Heure: " + dateHeure);
        System.out.println("📝 Réservations: " + reservations.size());
        System.out.println("👥 Total passagers: " + totalPassagers);
        
        Vehicule vehicule = vehiculeService.selectionnerMeilleurVehicule(totalPassagers, dateHeure);
        
        if (vehicule == null) {
            System.out.println("❌ Impossible de traiter - Pas de véhicule disponible");
            return null;
        }
        
        List<Hotel> cheminOptimal = cheminService.calculerCheminOptimal(reservations);
        
        System.out.println("\n🗺️  Chemin optimal:");
        System.out.print("   TNR");
        for (Hotel h : cheminOptimal) {
            System.out.print(" → " + h.getNom() + "(" + h.getDistanceDuAeroport() + "km)");
        }
        System.out.println(" → TNR");
        
        int distanceLivraison = cheminService.calculerDistanceLivraison(cheminOptimal);
        int distanceRetour = cheminService.calculerDistanceRetour(cheminOptimal);
        int distanceTotale = distanceLivraison + distanceRetour;
        
        double tempsLivraison = cheminService.convertirDistanceEnTemps(distanceLivraison);
        double tempsRetour = cheminService.convertirDistanceEnTemps(distanceRetour);
        
        System.out.println("\n📊 Distances:");
        System.out.println("   Livraison: " + distanceLivraison + " km");
        System.out.println("   Retour: " + distanceRetour + " km");
        System.out.println("   Total: " + distanceTotale + " km");
        
        System.out.println("\n⏱️  Temps estimés:");
        System.out.println("   Livraison: " + String.format("%.1f", tempsLivraison) + " min");
        System.out.println("   Retour: " + String.format("%.1f", tempsRetour) + " min");
        System.out.println("   Total: " + String.format("%.1f", tempsLivraison + tempsRetour) + " min");
        
        enregistrerTrajets(vehicule, reservations, cheminOptimal, dateHeure);
        
        return new ResultatTrajet(vehicule, reservations, cheminOptimal,
                                  distanceTotale, tempsLivraison, tempsRetour, dateHeure);
    }
    
    private void enregistrerTrajets(Vehicule vehicule, List<Reservation> reservations,
                                    List<Hotel> chemin, LocalDateTime dateHeure) {
        Integer ordre = cheminVehiculeRepository.getNextOrdre(vehicule.getId());
        
        for (Reservation reservation : reservations) {
            Distance distance = distanceRepository
                    .findByFromLocationAndToHotelId(reservation.getHotel(), reservation.getHotel().getId())
                    .orElseGet(() -> {
                        Distance newDist = new Distance(reservation.getHotel().getId(), reservation.getHotel(),
                                reservation.getHotel().getDistanceDuAeroport());
                        return distanceRepository.save(newDist);
                    });
            
            VehiculePris vp = new VehiculePris(reservation, vehicule, distance, dateHeure);
            vehiculePrisRepository.save(vp);
            
            CheminVehicule cv = new CheminVehicule(vehicule, vp, ordre++);
            cheminVehiculeRepository.save(cv);
        }
    }
    
    public List<ResultatTrajet> traiterToutesLesReservations() {
        List<ResultatTrajet> resultats = new ArrayList<>();
        
        System.out.println("\n" + "█".repeat(65));
        System.out.println("          TRAITEMENT DE TOUTES LES RÉSERVATIONS");
        System.out.println("█".repeat(65));
        
        Map<LocalDateTime, List<Reservation>> groupes = groupementService.grouperReservationsParFenetre();
        
        System.out.println("\n📊 Groupes à traiter: " + groupes.size());
        
        int groupeNum = 1;
        for (Map.Entry<LocalDateTime, List<Reservation>> entry : groupes.entrySet()) {
            System.out.println("\n" + "─".repeat(65));
            System.out.println("                GROUPE " + groupeNum++ + "/" + groupes.size());
            System.out.println("─".repeat(65));
            
            ResultatTrajet resultat = traiterGroupeReservations(entry.getValue(), entry.getKey());
            
            if (resultat != null) {
                resultats.add(resultat);
            }
        }
        
        return resultats;
    }
}