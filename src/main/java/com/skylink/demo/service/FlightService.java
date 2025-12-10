package com.skylink.demo.service;

import com.skylink.demo.dto.FlightResponseDto;
import com.skylink.demo.dto.FlightSearchRequest;
import com.skylink.demo.entity.Flight;

import java.util.List;

public interface FlightService {
    Flight createFlight(Flight flight);
    Flight updateFlight(Long id, Flight flight);
    void deleteFlight(Long id);
    List<FlightResponseDto> searchFlights(FlightSearchRequest request);
    List<Flight> getAllFlights();
    Flight enableDisableFlight(Long id, boolean enabled);
}
