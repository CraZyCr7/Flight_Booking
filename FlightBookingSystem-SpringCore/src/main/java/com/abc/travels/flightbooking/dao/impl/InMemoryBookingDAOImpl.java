package com.abc.travels.flightbooking.dao.impl;

import com.abc.travels.flightbooking.dao.BookingDAO;
import com.abc.travels.flightbooking.model.Booking;

import java.util.*;

public class InMemoryBookingDAOImpl implements BookingDAO {

    private Map<String, Booking> bookingMap = new HashMap<>();

    @Override
    public Booking saveBooking(Booking booking) {
        bookingMap.put(booking.getBookingId(), booking);
        return booking;
    }

    @Override
    public Booking getBookingById(String id) {
        return bookingMap.get(id);
    }

    @Override
    public void updateBooking(Booking booking) {
        bookingMap.put(booking.getBookingId(), booking);
    }
}
