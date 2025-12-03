package com.abc.travels.flightbooking.dao.impl;

import com.abc.travels.flightbooking.dao.BookingDAO;
import com.abc.travels.flightbooking.dao.FlightDAO;
import com.abc.travels.flightbooking.model.Booking;
import com.abc.travels.flightbooking.model.Flight;
import com.abc.travels.flightbooking.model.enums.FlightStatus;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class InMemoryFlightDAOImpl implements FlightDAO {

    private List<Flight> flights = new ArrayList<>();

    public void setFlights(List<Flight> flights) {
        this.flights = flights;
    }

    @Override
    public List<Flight> searchFlights(String src, String dest, LocalDate date) {
        return flights.stream()
                .filter(f -> f.getSource().equalsIgnoreCase(src)
                        && f.getDestination().equalsIgnoreCase(dest)
                        && f.getStatus() == FlightStatus.ACTIVE)
                .collect(Collectors.toList());
    }

    @Override
    public Flight getFlightById(String id) {
        return flights.stream()
                .filter(f -> f.getFlightId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void updateFlight(Flight flight) {}

    @Override
    public void addFlight(Flight flight) {
        flights.add(flight);
    }
}