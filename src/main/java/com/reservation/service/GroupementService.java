package com.reservation.service;

import com.reservation.model.Reservation;
import com.reservation.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class GroupementService {
    
    private static final int TEMPS_ATTENTE_MINUTES = 30;
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    public List<Reservation> getReservationsEnMemeTemps(LocalDateTime dateArrivee) {
        return reservationRepository.findByDateEtHeureArriveeOrderById(dateArrivee);
    }
    
    public List<Reservation> getReservationsDansFenetreAttente(LocalDateTime dateDebut) {
        LocalDateTime dateFin = dateDebut.plusMinutes(TEMPS_ATTENTE_MINUTES);
        return reservationRepository.findInWaitingWindow(dateDebut, dateFin);
    }
    
    public Map<LocalDateTime, List<Reservation>> grouperReservationsParFenetre() {
        List<Reservation> toutesReservations = reservationRepository.findUnassigned();
        Map<LocalDateTime, List<Reservation>> groupes = new LinkedHashMap<>();
        Set<Integer> reservationsTraitees = new HashSet<>();
        
        for (Reservation r : toutesReservations) {
            if (reservationsTraitees.contains(r.getId())) continue;
            
            LocalDateTime heureArrivee = r.getDateEtHeureArrivee();
            List<Reservation> groupe = getReservationsDansFenetreAttente(heureArrivee);
            
            groupe = groupe.stream()
                    .filter(res -> !reservationsTraitees.contains(res.getId()))
                    .collect(Collectors.toList());
            
            if (!groupe.isEmpty()) {
                groupes.put(heureArrivee, groupe);
                groupe.forEach(res -> reservationsTraitees.add(res.getId()));
            }
        }
        
        return groupes;
    }
    
    public List<Reservation> filtrerReservationsCompatibles(List<Reservation> reservations, 
                                                             int placesDisponibles) {
        List<Reservation> compatibles = new ArrayList<>();
        int placesUtilisees = 0;
        
        for (Reservation r : reservations) {
            if (placesUtilisees + r.getNbPassager() <= placesDisponibles) {
                compatibles.add(r);
                placesUtilisees += r.getNbPassager();
            }
        }
        
        return compatibles;
    }
    
    public int getTempsAttenteMinutes() {
        return TEMPS_ATTENTE_MINUTES;
    }

}