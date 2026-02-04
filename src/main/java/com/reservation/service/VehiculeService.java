package com.reservation.service;

import com.reservation.DTOs.VehiculeScore;
import com.reservation.model.Vehicule;
import com.reservation.repository.VehiculeRepository;
import com.reservation.repository.VehiculePrisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class VehiculeService {
    
    @Autowired
    private VehiculeRepository vehiculeRepository;
    
    @Autowired
    private VehiculePrisRepository vehiculePrisRepository;
    
        public Vehicule selectionnerMeilleurVehicule(int nbPassagers, LocalDateTime dateHeure) {
    
            System.out.println("\n🔍 Recherche du meilleur véhicule pour " + nbPassagers + " passagers...");
    
            
    
            List<Vehicule> vehiculesCompatibles = vehiculeRepository
    
                    .findByNbPlaceGreaterThanEqualOrderByNbPlace(nbPassagers);
    
            
    
            if (vehiculesCompatibles.isEmpty()) {
    
                System.out.println("❌ Aucun véhicule avec assez de places disponible!");
    
                return null;
    
            }
    
            
    
            System.out.println("📋 Véhicules compatibles trouvés: " + vehiculesCompatibles.size());
    
            
    
            List<VehiculeScore> scores = new ArrayList<>();
    
            
    
            for (Vehicule v : vehiculesCompatibles) {
    
                long nbTrajets = vehiculePrisRepository.countByVehiculeId(v.getId());
    
                int placesRestantes = v.getNbPlace() - nbPassagers;
    
                boolean isGasoil = v.getCarburant() == Vehicule.CARBURANT_GASOIL;
    
                
    
                VehiculeScore score = new VehiculeScore(v, placesRestantes, nbTrajets, isGasoil);
    
                scores.add(score);
    
                
    
                System.out.println(String.format("   • N°%d: %d places, %d trajets, %s, %d restantes",
    
                        v.getNumero(), v.getNbPlace(), nbTrajets, 
    
                        v.getCarburantNom(), placesRestantes));
    
            }
    
            
    
            Collections.sort(scores);
    
            
    
            List<VehiculeScore> meilleurs = new ArrayList<>();
    
            VehiculeScore premier = scores.get(0);
    
            
    
            for (VehiculeScore s : scores) {
    
                if (s.compareTo(premier) == 0) {
    
                    meilleurs.add(s);
    
                }
    
            }
    
            
    
            VehiculeScore selection;
    
            if (meilleurs.size() > 1) {
    
                System.out.println("⚖️  Égalité entre " + meilleurs.size() + " véhicules → Sélection aléatoire");
    
                Random random = new Random();
    
                selection = meilleurs.get(random.nextInt(meilleurs.size()));
    
            } else {
    
                selection = premier;
    
            }
    
            
    
            System.out.println("✅ Véhicule sélectionné: N°" + selection.getVehicule().getNumero());
    
            return selection.getVehicule();
    
        }
    
    
    
        public List<Vehicule> findAll() {
    
            return vehiculeRepository.findAll();
    
        }
    
    
    
        public Vehicule save(Vehicule vehicule) {
    
            return vehiculeRepository.save(vehicule);
    
        }
    
    
    
            public Vehicule findById(Integer id) {
    
    
    
                return vehiculeRepository.findById(id).orElseThrow(() -> new RuntimeException("Vehicule not found"));
    
    
    
            }
    
    
    
        
    
    
    
            public void deleteById(Integer id) {
    
    
    
                vehiculeRepository.deleteById(id);
    
    
    
            }
    
    
    
        }
    
    
    
        
    
    