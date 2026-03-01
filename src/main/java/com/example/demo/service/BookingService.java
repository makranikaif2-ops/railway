package com.example.demo.service;

import com.example.demo.entity.Booking;

public interface BookingService {
    Booking saveBooking(Booking booking);
    Booking findByPnr(String pnr);
}
