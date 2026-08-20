package com.app.service;

import java.util.List;

import com.app.entity.ServiceBooking;

public interface ServiceBookingService {

    ServiceBooking saveBooking(ServiceBooking booking);

    List<ServiceBooking> getAllBookings();

    ServiceBooking getBookingById(Long id);

    ServiceBooking updateBooking(Long id, ServiceBooking booking);

    void deleteBooking(Long id);
}