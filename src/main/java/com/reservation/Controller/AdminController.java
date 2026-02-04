package com.reservation.Controller;

import com.reservation.model.Vehicule;
import com.reservation.service.VehiculeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/vehicules")
public class AdminController {

    @Autowired
    private VehiculeService vehiculeService;

    @GetMapping("")
    public String listVehicules(Model model) {
        model.addAttribute("vehicules", vehiculeService.findAll());
        return "Admin/Vehicule/list";
    }

    @GetMapping("/new")
    public String newVehiculeForm(Model model) {
        model.addAttribute("vehicule", new Vehicule());
        return "Admin/Vehicule/form";
    }

    @PostMapping("/save")
    public String saveVehicule(Vehicule vehicule) {
        vehiculeService.save(vehicule);
        return "redirect:/admin/vehicules";
    }

    @GetMapping("/edit/{id}")
    public String editVehiculeForm(@PathVariable Integer id, Model model) {
        Vehicule vehicule = vehiculeService.findById(id);
        model.addAttribute("vehicule", vehicule);
        return "Admin/Vehicule/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteVehicule(@PathVariable Integer id) {
        vehiculeService.deleteById(id);
        return "redirect:/admin/vehicules";
    }
}
