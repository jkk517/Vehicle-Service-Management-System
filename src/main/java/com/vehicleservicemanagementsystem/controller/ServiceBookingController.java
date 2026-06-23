package com.vehicleservicemanagementsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.vehicleservicemanagementsystem.entity.ServiceBooking;
import com.vehicleservicemanagementsystem.service.ServiceBookingService;

@RestController
@RequestMapping("/bookings")
public class ServiceBookingController {

    private final ServiceBookingService serviceBookingService;

    public ServiceBookingController(ServiceBookingService serviceBookingService) {
        this.serviceBookingService = serviceBookingService;
    }

    @PostMapping
    public ServiceBooking saveBooking(@RequestBody ServiceBooking booking) {
        return serviceBookingService.saveBooking(booking);
    }

    @GetMapping
    public List<ServiceBooking> getAllBookings() {
        return serviceBookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public ServiceBooking getBookingById(@PathVariable Long id) {
        return serviceBookingService.getBookingById(id);
    }

    @PutMapping("/{id}")
    public ServiceBooking updateBooking(@PathVariable Long id,
                                        @RequestBody ServiceBooking booking) {
        return serviceBookingService.updateBooking(id, booking);
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Long id) {
        serviceBookingService.deleteBooking(id);
        return "Booking Deleted Successfully";
    }
}