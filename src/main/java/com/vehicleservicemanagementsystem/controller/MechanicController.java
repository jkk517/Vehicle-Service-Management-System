package com.vehicleservicemanagementsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.vehicleservicemanagementsystem.entity.Mechanic;
import com.vehicleservicemanagementsystem.service.MechanicService;

@RestController
@RequestMapping("/mechanics")
public class MechanicController {

    private final MechanicService mechanicService;

    public MechanicController(MechanicService mechanicService) {
        this.mechanicService = mechanicService;
    }

    @PostMapping
    public Mechanic saveMechanic(@RequestBody Mechanic mechanic) {
        return mechanicService.saveMechanic(mechanic);
    }

    @GetMapping
    public List<Mechanic> getAllMechanics() {
        return mechanicService.getAllMechanics();
    }

    @GetMapping("/{id}")
    public Mechanic getMechanicById(@PathVariable Long id) {
        return mechanicService.getMechanicById(id);
    }

    @PutMapping("/{id}")
    public Mechanic updateMechanic(@PathVariable Long id,
                                   @RequestBody Mechanic mechanic) {
        return mechanicService.updateMechanic(id, mechanic);
    }

    @DeleteMapping("/{id}")
    public String deleteMechanic(@PathVariable Long id) {
        mechanicService.deleteMechanic(id);
        return "Mechanic Deleted Successfully";
    }
}