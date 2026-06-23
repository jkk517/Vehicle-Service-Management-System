package com.vehicleservicemanagementsystem.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.vehicleservicemanagementsystem.entity.ServiceBooking;
import com.vehicleservicemanagementsystem.repository.ServiceBookingRepository;

@Service
public class ServiceBookingServiceImpl implements ServiceBookingService {

    private final ServiceBookingRepository serviceBookingRepository;

    public ServiceBookingServiceImpl(ServiceBookingRepository serviceBookingRepository) {
        this.serviceBookingRepository = serviceBookingRepository;
    }

    @Override
    public ServiceBooking saveBooking(ServiceBooking booking) {
        return serviceBookingRepository.save(booking);
    }

    @Override
    public List<ServiceBooking> getAllBookings() {
        return serviceBookingRepository.findAll();
    }

    @Override
    public ServiceBooking getBookingById(Long id) {
        return serviceBookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking Not Found"));
    }

    @Override
    public ServiceBooking updateBooking(Long id, ServiceBooking booking) {

        ServiceBooking existing = getBookingById(id);

        existing.setBookingDate(booking.getBookingDate());
        existing.setStatus(booking.getStatus());

        return serviceBookingRepository.save(existing);
    }

    @Override
    public void deleteBooking(Long id) {
        serviceBookingRepository.deleteById(id);
    }
}