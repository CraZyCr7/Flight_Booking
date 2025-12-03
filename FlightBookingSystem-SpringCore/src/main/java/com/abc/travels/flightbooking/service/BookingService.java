package com.abc.travels.flightbooking.service;

import java.time.LocalDate;
import java.util.List;

import com.abc.travels.flightbooking.model.*;

public interface BookingService {
    Booking createBooking(Flight flight, List<Passenger> passengers, LocalDate travelDate);
    Booking getBooking(String id);
    Booking cancelBooking(String id);
}
