package com.reservation.repository;

import com.reservation.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Integer> {
    
    Optional<Hotel> findByNom(String nom);
    
    List<Hotel> findByDistanceDuAeroportLessThanEqualOrderByDistanceDuAeroport(Integer distance);
    
    @Query("SELECT h FROM Hotel h ORDER BY h.distanceDuAeroport ASC")
    List<Hotel> findAllOrderByDistance();
    
    @Query("SELECT h FROM Hotel h WHERE h.lieu = :lieu")
    List<Hotel> findByLieu(@Param("lieu") String lieu);
}