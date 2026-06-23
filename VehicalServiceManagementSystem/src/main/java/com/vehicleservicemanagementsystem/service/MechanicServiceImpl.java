package com.vehicleservicemanagementsystem.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.vehicleservicemanagementsystem.entity.Mechanic;
import com.vehicleservicemanagementsystem.repository.MechanicRepository;

@Service
public class MechanicServiceImpl implements MechanicService {

    private final MechanicRepository mechanicRepository;

    public MechanicServiceImpl(MechanicRepository mechanicRepository) {
        this.mechanicRepository = mechanicRepository;
    }

    @Override
    public Mechanic saveMechanic(Mechanic mechanic) {
        return mechanicRepository.save(mechanic);
    }

    @Override
    public List<Mechanic> getAllMechanics() {
        return mechanicRepository.findAll();
    }

    @Override
    public Mechanic getMechanicById(Long id) {
        return mechanicRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mechanic Not Found"));
    }

    @Override
    public Mechanic updateMechanic(Long id, Mechanic mechanic) {

        Mechanic existing = getMechanicById(id);

        existing.setMechanicName(mechanic.getMechanicName());
        existing.setSpecialization(mechanic.getSpecialization());
        existing.setPhoneNumber(mechanic.getPhoneNumber());

        return mechanicRepository.save(existing);
    }

    @Override
    public void deleteMechanic(Long id) {
        mechanicRepository.deleteById(id);
    }
}