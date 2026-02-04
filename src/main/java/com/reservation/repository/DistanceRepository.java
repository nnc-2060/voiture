package com.reservation.repository;

import com.reservation.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DistanceRepository extends JpaRepository<Distance, Integer> {
    
    /**
     * Trouve la distance entre un point de départ et un hôtel
     */
    Optional<Distance> findByFromLocationAndToHotelId(Hotel fromLocation, Integer hotelId);
    
    /**
     * Toutes les distances depuis l'aéroport (TNR)
     */
    @Query("SELECT d FROM Distance d WHERE d.fromLocation = 4 ORDER BY d.distance")
    List<Distance> findFromAeroport();
    
    /**
     * Distance la plus courte depuis TNR vers un hôtel
     */
    @Query("SELECT d FROM Distance d " +
           "WHERE d.fromLocation = 4 AND d.toHotel.id = :hotelId " +
           "ORDER BY d.distance")
    List<Distance> findShortestFromAeroport(@Param("hotelId") Integer hotelId);
    
    /**
     * Toutes les distances vers un hôtel
     */
    List<Distance> findByToHotelId(Integer hotelId);
    
    /**
     * Distance par point de départ
     */
    List<Distance> findByFromLocation(Integer fromLocation);
    
    /**
     * Distance minimale depuis TNR
     */
    @Query("SELECT MIN(d.distance) FROM Distance d " +
           "WHERE d.fromLocation = 4 AND d.toHotel.id = :hotelId")
    Integer findMinDistanceFromTNR(@Param("hotelId") Integer hotelId);
}