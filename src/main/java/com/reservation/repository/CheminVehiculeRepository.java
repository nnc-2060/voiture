package com.reservation.repository;

import com.reservation.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CheminVehiculeRepository extends JpaRepository<CheminVehicule, Integer> {
    
    /**
     * Chemin d'un véhicule ordonné
     */
    List<CheminVehicule> findByVehiculeIdOrderByOrdre(Integer vehiculeId);
    
    /**
     * Supprime tous les chemins d'un véhicule
     */
    @Modifying
    @Query("DELETE FROM CheminVehicule cv WHERE cv.vehicule.id = :vehiculeId")
    void deleteByVehiculeId(@Param("vehiculeId") Integer vehiculeId);
    
    /**
     * Prochain ordre pour un véhicule
     */
    @Query("SELECT COALESCE(MAX(cv.ordre), 0) + 1 FROM CheminVehicule cv " +
           "WHERE cv.vehicule.id = :vehiculeId")
    Integer getNextOrdre(@Param("vehiculeId") Integer vehiculeId);
    
    /**
     * Compte les étapes d'un véhicule
     */
    Long countByVehiculeId(Integer vehiculeId);
    
    /**
     * Chemins par véhicule pris
     */
    List<CheminVehicule> findByVehiculePrisId(Integer vehiculePrisId);
}