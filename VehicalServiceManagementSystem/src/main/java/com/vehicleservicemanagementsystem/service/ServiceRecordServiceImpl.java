package com.vehicleservicemanagementsystem.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.vehicleservicemanagementsystem.entity.ServiceRecord;
import com.vehicleservicemanagementsystem.repository.ServiceRecordRepository;

@Service
public class ServiceRecordServiceImpl implements ServiceRecordService {

    private final ServiceRecordRepository serviceRecordRepository;

    public ServiceRecordServiceImpl(ServiceRecordRepository serviceRecordRepository) {
        this.serviceRecordRepository = serviceRecordRepository;
    }

    @Override
    public ServiceRecord saveServiceRecord(ServiceRecord serviceRecord) {
        return serviceRecordRepository.save(serviceRecord);
    }

    @Override
    public List<ServiceRecord> getAllServiceRecords() {
        return serviceRecordRepository.findAll();
    }

    @Override
    public ServiceRecord getServiceRecordById(Long id) {
        return serviceRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Service Record Not Found"));
    }

    @Override
    public ServiceRecord updateServiceRecord(Long id, ServiceRecord serviceRecord) {

        ServiceRecord existing = getServiceRecordById(id);

        existing.setServiceDate(serviceRecord.getServiceDate());
        existing.setServiceType(serviceRecord.getServiceType());
        existing.setCost(serviceRecord.getCost());
        existing.setRemarks(serviceRecord.getRemarks());

        return serviceRecordRepository.save(existing);
    }

    @Override
    public void deleteServiceRecord(Long id) {
        serviceRecordRepository.deleteById(id);
    }
}