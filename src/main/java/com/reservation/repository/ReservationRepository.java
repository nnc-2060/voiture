package com.reservation.repository;

import com.reservation.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    
    /**
     * Trouve les réservations arrivant exactement à la même heure
     */
    List<Reservation> findByDateEtHeureArriveeOrderById(LocalDateTime dateHeureArrivee);
    
    /**
     * Trouve les réservations dans une fenêtre de temps (pour l'attente de 30 min)
     */
    @Query("SELECT r FROM Reservation r " +
           "WHERE r.dateEtHeureArrivee >= :start AND r.dateEtHeureArrivee <= :end " +
           "ORDER BY r.dateEtHeureArrivee")
    List<Reservation> findInWaitingWindow(@Param("start") LocalDateTime start, 
                                          @Param("end") LocalDateTime end);
    
    /**
     * Trouve les réservations par hôtel
     */
    List<Reservation> findByHotelId(Integer hotelId);
    
    /**
     * Réservations non encore assignées à un véhicule
     */
    @Query("SELECT r FROM Reservation r " +
           "WHERE r.id NOT IN (SELECT vp.reservation.id FROM VehiculePris vp) " +
           "ORDER BY r.dateEtHeureArrivee")
    List<Reservation> findUnassigned();
    
    /**
     * Compte le nombre total de passagers pour une liste de réservations
     */
    @Query("SELECT COALESCE(SUM(r.nbPassager), 0) FROM Reservation r WHERE r.id IN :ids")
    Integer sumPassagersByIds(@Param("ids") List<Integer> ids);
    
    /**
     * Trouve toutes les réservations triées par date d'arrivée
     */
    List<Reservation> findAllByOrderByDateEtHeureArrivee();
    
    /**
     * Réservations par nom de client
     */
    List<Reservation> findByNomContainingIgnoreCase(String nom);
    
    /**
     * Réservations à une date donnée (sans l'heure)
     */
    @Query("SELECT r FROM Reservation r WHERE DATE(r.dateEtHeureArrivee) = DATE(:date)")
    List<Reservation> findByDate(@Param("date") LocalDateTime date);
}