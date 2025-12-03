package com.abc.travels.flightbooking.service;

import java.time.LocalDate;
import java.util.List;

import com.abc.travels.flightbooking.model.Flight;

public interface FlightService {
    List<Flight> searchFlights(String src, String dest, LocalDate date);
    Flight getFlightDetails(String id);
}
