package com.skylink.demo.controller;

import com.skylink.demo.dto.FlightResponseDto;
import com.skylink.demo.dto.FlightSearchRequest;
import com.skylink.demo.entity.Flight;
import com.skylink.demo.service.FlightService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    // Admin APIs
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Flight addFlight(@RequestBody Flight flight) {
        return flightService.createFlight(flight);
    }

    @PutMapping("/{id}")
    public Flight updateFlight(@PathVariable Long id, @RequestBody Flight flight) {
        return flightService.updateFlight(id, flight);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
    }

    @PatchMapping("/{id}/status")
    public Flight enableDisable(@PathVariable Long id, @RequestParam boolean enabled) {
        return flightService.enableDisableFlight(id, enabled);
    }

    @GetMapping
    public List<Flight> getAll() {
        return flightService.getAllFlights();
    }

    // Search Flights
    @PostMapping("/search")
    public List<FlightResponseDto> searchFlights(@Valid @RequestBody FlightSearchRequest request) {
        return flightService.searchFlights(request);
    }
}
