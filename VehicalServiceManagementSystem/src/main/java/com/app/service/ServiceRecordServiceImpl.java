package com.app.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.dto.ServiceRecordRequest;
import com.app.dto.ServiceRecordResponse;
import com.app.entity.ServiceRecord;
import com.app.entity.Vehicle;
import com.app.repository.ServiceRecordRepository;
import com.app.repository.VehicleRepository;

@Service
public class ServiceRecordServiceImpl implements ServiceRecordService {

    private final ServiceRecordRepository serviceRecordRepository;
    private final VehicleRepository vehicleRepository;

    public ServiceRecordServiceImpl(ServiceRecordRepository serviceRecordRepository,
                                    VehicleRepository vehicleRepository) {
        this.serviceRecordRepository = serviceRecordRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public ServiceRecordResponse saveServiceRecord(ServiceRecordRequest request) {

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle Not Found"));

        ServiceRecord serviceRecord = new ServiceRecord();
        serviceRecord.setServiceDate(request.getServiceDate());
        serviceRecord.setServiceType(request.getServiceType());
        serviceRecord.setCost(request.getCost());
        serviceRecord.setRemarks(request.getRemarks());
        serviceRecord.setVehicle(vehicle);

        ServiceRecord saved = serviceRecordRepository.save(serviceRecord);

        return mapToResponse(saved);
    }

    @Override
    public List<ServiceRecordResponse> getAllServiceRecords() {

        return serviceRecordRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ServiceRecordResponse getServiceRecordById(Long id) {

        ServiceRecord serviceRecord = serviceRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service Record Not Found"));

        return mapToResponse(serviceRecord);
    }

    @Override
    public ServiceRecordResponse updateServiceRecord(Long id,
                                                     ServiceRecordRequest request) {

        ServiceRecord existing = serviceRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service Record Not Found"));

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle Not Found"));

        existing.setServiceDate(request.getServiceDate());
        existing.setServiceType(request.getServiceType());
        existing.setCost(request.getCost());
        existing.setRemarks(request.getRemarks());
        existing.setVehicle(vehicle);

        ServiceRecord updated = serviceRecordRepository.save(existing);

        return mapToResponse(updated);
    }

    @Override
    public void deleteServiceRecord(Long id) {
        serviceRecordRepository.deleteById(id);
    }

    private ServiceRecordResponse mapToResponse(ServiceRecord serviceRecord) {

        ServiceRecordResponse response = new ServiceRecordResponse();

        response.setServiceId(serviceRecord.getServiceId());
        response.setServiceDate(serviceRecord.getServiceDate());
        response.setServiceType(serviceRecord.getServiceType());
        response.setCost(serviceRecord.getCost());
        response.setRemarks(serviceRecord.getRemarks());

        if (serviceRecord.getVehicle() != null) {
            response.setVehicleId(serviceRecord.getVehicle().getVehicleId());
            response.setVehicleNumber(serviceRecord.getVehicle().getVehicleNumber());
        }

        return response;
    }
}