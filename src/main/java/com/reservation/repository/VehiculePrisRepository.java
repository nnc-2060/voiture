package com.reservation.repository;

import com.reservation.model.VehiculePris;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VehiculePrisRepository extends JpaRepository<VehiculePris, Integer> {
    
    /**
     * Trajets d'un véhicule
     */
    List<VehiculePris> findByVehiculeIdOrderByDatePris(Integer vehiculeId);
    
    /**
     * Compte les trajets d'un véhicule
     */
    Long countByVehiculeId(Integer vehiculeId);
    
    /**
     * Vérifie si une réservation est déjà assignée
     */
    boolean existsByReservationId(Integer reservationId);
    
    /**
     * Trajets à une date donnée
     */
    @Query("SELECT vp FROM VehiculePris vp WHERE DATE(vp.datePris) = DATE(:date)")
    List<VehiculePris> findByDate(@Param("date") LocalDateTime date);
    
    /**
     * Places occupées dans un véhicule à un moment donné
     */
    @Query("SELECT COALESCE(SUM(vp.reservation.nbPassager), 0) FROM VehiculePris vp " +
           "WHERE vp.vehicule.id = :vehiculeId AND vp.datePris = :dateTime")
    Integer getOccupiedPlaces(@Param("vehiculeId") Integer vehiculeId, 
                              @Param("dateTime") LocalDateTime dateTime);
    
    /**
     * Tous les trajets triés par date
     */
    List<VehiculePris> findAllByOrderByDatePris();
    
    /**
     * Trajets par réservation
     */
    List<VehiculePris> findByReservationId(Integer reservationId);
    
    /**
     * Trajets entre deux dates
     */
    @Query("SELECT vp FROM VehiculePris vp " +
           "WHERE vp.datePris BETWEEN :start AND :end " +
           "ORDER BY vp.datePris")
    List<VehiculePris> findBetweenDates(@Param("start") LocalDateTime start, 
                                        @Param("end") LocalDateTime end);
}