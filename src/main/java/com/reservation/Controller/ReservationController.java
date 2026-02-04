package com.reservation.Controller;

import com.reservation.model.Vehicule;
import com.reservation.service.VehiculeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/vehicules")
public class ReservationController {

    @Autowired
    private VehiculeService vehiculeService;

    @GetMapping("/meilleur")
    public Vehicule getMeilleurVehicule(@RequestParam int nbPassagers, @RequestParam String dateHeure) {
        LocalDateTime parsedDateHeure = LocalDateTime.parse(dateHeure);
        return vehiculeService.selectionnerMeilleurVehicule(nbPassagers, parsedDateHeure);
    }
}
