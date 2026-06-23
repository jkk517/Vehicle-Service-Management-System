package com.vehicleservicemanagementsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vehicleservicemanagementsystem.entity.ServiceBooking;

@Repository
public interface ServiceBookingRepository extends JpaRepository<ServiceBooking, Long> {

    List<ServiceBooking> findByStatus(String status);

    List<ServiceBooking> findByCustomerCustomerId(Long customerId);

    List<ServiceBooking> findByVehicleVehicleId(Long vehicleId);
}