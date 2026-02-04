package com.reservation.service;

import com.reservation.DTOs.*;
import com.reservation.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class ReservationService {
    
    @Autowired
    private GroupementService groupementService;
    
    @Autowired
    private VehiculeService vehiculeService;
    
    @Autowired
    private CheminService cheminService;
    
    @Autowired
    private TrajetService trajetService;
    
    @Autowired
    private AffichageService affichageService;
    
    // ═══════════════════════════════════════════════════════════════════════
    //                   FONCTIONS DE REGROUPEMENT (déléguées)
    // ═══════════════════════════════════════════════════════════════════════
    
    public List<Reservation> getReservationsEnMemeTemps(LocalDateTime dateArrivee) {
        return groupementService.getReservationsEnMemeTemps(dateArrivee);
    }
    
    public List<Reservation> getReservationsDansFenetreAttente(LocalDateTime dateDebut) {
        return groupementService.getReservationsDansFenetreAttente(dateDebut);
    }
    
    public Map<LocalDateTime, List<Reservation>> grouperReservationsParFenetre() {
        return groupementService.grouperReservationsParFenetre();
    }
    
    public List<Reservation> filtrerReservationsCompatibles(List<Reservation> reservations, 
                                                             int placesDisponibles) {
        return groupementService.filtrerReservationsCompatibles(reservations, placesDisponibles);
    }
    
    // ═══════════════════════════════════════════════════════════════════════
    //                   SÉLECTION DE VÉHICULE (déléguée)
    // ═══════════════════════════════════════════════════════════════════════
    
    public Vehicule selectionnerMeilleurVehicule(int nbPassagers, LocalDateTime dateHeure) {
        return vehiculeService.selectionnerMeilleurVehicule(nbPassagers, dateHeure);
    }
    
    // ═══════════════════════════════════════════════════════════════════════
    //                   CALCUL DE CHEMIN OPTIMAL (délégué)
    // ═══════════════════════════════════════════════════════════════════════
    
    public List<Hotel> calculerCheminOptimal(List<Reservation> reservations) {
        return cheminService.calculerCheminOptimal(reservations);
    }
    
    public int calculerDistanceLivraison(List<Hotel> chemin) {
        return cheminService.calculerDistanceLivraison(chemin);
    }
    
    public int calculerDistanceRetour(List<Hotel> chemin) {
        return cheminService.calculerDistanceRetour(chemin);
    }
    
    public int calculerDistanceTotale(List<Hotel> chemin) {
        return cheminService.calculerDistanceTotale(chemin);
    }
    
    public double convertirDistanceEnTemps(int distanceKm) {
        return cheminService.convertirDistanceEnTemps(distanceKm);
    }
    
    // ═══════════════════════════════════════════════════════════════════════
    //                   TRAITEMENT PRINCIPAL (délégué)
    // ═══════════════════════════════════════════════════════════════════════
    
    public ResultatTrajet traiterGroupeReservations(List<Reservation> reservations,
                                                     LocalDateTime dateHeure) {
        return trajetService.traiterGroupeReservations(reservations, dateHeure);
    }
    
    public List<ResultatTrajet> traiterToutesLesReservations() {
        return trajetService.traiterToutesLesReservations();
    }
    
    // ═══════════════════════════════════════════════════════════════════════
    //                   FONCTIONS D'AFFICHAGE (déléguées)
    // ═══════════════════════════════════════════════════════════════════════
    
    public void afficherResumeHotels() {
        affichageService.afficherResumeHotels();
    }
    
    public void afficherResumeVehicules() {
        affichageService.afficherResumeVehicules();
    }
    
    public void afficherResumeReservations() {
        affichageService.afficherResumeReservations();
    }
    
    public void afficherStatistiques(List<ResultatTrajet> resultats) {
        affichageService.afficherStatistiques(resultats);
    }
    
    public void afficherTitreApplication() {
        affichageService.afficherTitreApplication();
    }
    
    // ═══════════════════════════════════════════════════════════════════════
    //                   GETTERS POUR LES CONSTANTES
    // ═══════════════════════════════════════════════════════════════════════
    
    public int getTempsAttenteMinutes() {
        return groupementService.getTempsAttenteMinutes();
    }
    
    public double getVitesseMoyenneKmh() {
        return cheminService.getVitesseMoyenneKmh();
    }
    
    // ═══════════════════════════════════════════════════════════════════════
    //                   GETTERS POUR LES SERVICES
    // ═══════════════════════════════════════════════════════════════════════
    
    public GroupementService getGroupementService() {
        return groupementService;
    }
    
    public VehiculeService getVehiculeService() {
        return vehiculeService;
    }
    
    public CheminService getCheminService() {
        return cheminService;
    }
    
    public TrajetService getTrajetService() {
        return trajetService;
    }
    
    public AffichageService getAffichageService() {
        return affichageService;
    }
    
    // ═══════════════════════════════════════════════════════════════════════
    //                   POINT D'ENTRÉE DE L'APPLICATION
    // ═══════════════════════════════════════════════════════════════════════
    
    public void startApplication() {
        affichageService.afficherTitreApplication();
        
        affichageService.afficherResumeHotels();
        affichageService.afficherResumeVehicules();
        affichageService.afficherResumeReservations();
        
        List<ResultatTrajet> resultats = traiterToutesLesReservations();
        affichageService.afficherStatistiques(resultats);
    }
}