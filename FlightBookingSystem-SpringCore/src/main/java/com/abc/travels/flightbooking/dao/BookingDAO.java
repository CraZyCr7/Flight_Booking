package com.abc.travels.flightbooking.dao;

import com.abc.travels.flightbooking.model.Booking;

public interface BookingDAO {
    Booking saveBooking(Booking booking);
    Booking getBookingById(String id);
    void updateBooking(Booking booking);
}
