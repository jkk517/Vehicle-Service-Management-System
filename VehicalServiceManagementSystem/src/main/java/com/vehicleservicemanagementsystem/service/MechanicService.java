package com.vehicleservicemanagementsystem.service;

import java.util.List;
import com.vehicleservicemanagementsystem.entity.Mechanic;

public interface MechanicService {

    Mechanic saveMechanic(Mechanic mechanic);

    List<Mechanic> getAllMechanics();

    Mechanic getMechanicById(Long id);

    Mechanic updateMechanic(Long id, Mechanic mechanic);

    void deleteMechanic(Long id);
}