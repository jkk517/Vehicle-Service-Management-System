package com.vehicleservicemanagementsystem.service;

import java.util.List;
import com.vehicleservicemanagementsystem.entity.Vehicle;

public interface VehicleService {

    Vehicle saveVehicle(Vehicle vehicle);

    List<Vehicle> getAllVehicles();

    Vehicle getVehicleById(Long id);

    Vehicle updateVehicle(Long id, Vehicle vehicle);

    void deleteVehicle(Long id);
}