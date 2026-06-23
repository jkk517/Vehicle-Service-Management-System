package com.vehicleservicemanagementsystem.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vehicleservicemanagementsystem.entity.ServiceRecord;

@Repository
public interface ServiceRecordRepository extends JpaRepository<ServiceRecord, Long> {

    List<ServiceRecord> findByVehicleVehicleId(Long vehicleId);

    List<ServiceRecord> findByServiceType(String serviceType);

    List<ServiceRecord> findByServiceDate(LocalDate serviceDate);
}