package com.reservation.repository;

import com.reservation.model.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Integer> {
    
    Optional<Vehicule> findByNumero(Integer numero);
    
    /**
     * Trouve les véhicules avec au moins nbPlaces places
     */
    List<Vehicule> findByNbPlaceGreaterThanEqualOrderByNbPlace(Integer nbPlaces);
    
    /**
     * Trouve les véhicules par type de carburant
     */
    List<Vehicule> findByCarburant(Integer carburant);
    
    /**
     * Véhicules gasoil avec assez de places
     */
    @Query("SELECT v FROM Vehicule v " +
           "WHERE v.nbPlace >= :places AND v.carburant = 1 " +
           "ORDER BY v.nbPlace")
    List<Vehicule> findGasoilWithMinPlaces(@Param("places") Integer places);
    
    /**
     * Compte le nombre de trajets par véhicule
     */
    @Query("SELECT COUNT(vp) FROM VehiculePris vp WHERE vp.vehicule.id = :vehiculeId")
    Long countTrajetsByVehiculeId(@Param("vehiculeId") Integer vehiculeId);
    
    /**
     * Trouve les véhicules avec leurs statistiques
     */
    @Query("SELECT v, COUNT(vp) as trajets FROM Vehicule v " +
           "LEFT JOIN VehiculePris vp ON vp.vehicule.id = v.id " +
           "WHERE v.nbPlace >= :places " +
           "GROUP BY v.id " +
           "ORDER BY trajets ASC, v.carburant ASC, v.nbPlace ASC")
    List<Object[]> findVehiculesWithStats(@Param("places") Integer places);
    
    /**
     * Véhicules triés par priorité (gasoil d'abord)
     */
    @Query("SELECT v FROM Vehicule v ORDER BY v.carburant ASC, v.nbPlace ASC")
    List<Vehicule> findAllOrderByPriority();
}