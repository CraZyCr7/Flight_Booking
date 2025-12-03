package com.abc.travels.flightbooking.dao;

import java.time.LocalDate;
import java.util.List;
import com.abc.travels.flightbooking.model.Flight;

public interface FlightDAO {
    List<Flight> searchFlights(String src, String dest, LocalDate date);
    Flight getFlightById(String id);
    void updateFlight(Flight flight);
    void addFlight(Flight flight);
}
