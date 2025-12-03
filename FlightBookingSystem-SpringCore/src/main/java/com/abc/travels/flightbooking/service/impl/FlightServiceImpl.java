package com.abc.travels.flightbooking.service.impl;

import com.abc.travels.flightbooking.dao.FlightDAO;
import com.abc.travels.flightbooking.model.Flight;
import com.abc.travels.flightbooking.service.FlightService;

import java.time.LocalDate;
import java.util.List;

public class FlightServiceImpl implements FlightService {

    private final FlightDAO flightDAO;

    public FlightServiceImpl(FlightDAO flightDAO) {
        this.flightDAO = flightDAO;
    }

    @Override
    public List<Flight> searchFlights(String src, String dest, LocalDate date) {
        return flightDAO.searchFlights(src, dest, date);
    }

    @Override
    public Flight getFlightDetails(String id) {
        return flightDAO.getFlightById(id);
    }
}
