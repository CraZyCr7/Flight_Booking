package com.skylink.demo.service.impl;

import com.skylink.demo.dto.FlightResponseDto;
import com.skylink.demo.dto.FlightSearchRequest;
import com.skylink.demo.entity.Flight;
import com.skylink.demo.exception.BadRequestException;
import com.skylink.demo.exception.ResourceNotFoundException;
import com.skylink.demo.repository.FlightRepository;
import com.skylink.demo.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;

    @Override
    public Flight createFlight(Flight flight) {
        // Basic validation
        if (flight.getDepartureTime() == null || flight.getArrivalTime() == null) {
            throw new BadRequestException("Departure and arrival time are required");
        }
        if (flight.getDepartureTime().isAfter(flight.getArrivalTime())) {
            throw new BadRequestException("Departure time must be before arrival time");
        }
        if (flight.getTotalSeats() == null || flight.getTotalSeats() <= 0) {
            throw new BadRequestException("Total seats must be > 0");
        }
        if (flight.getFarePerSeat() == null || flight.getFarePerSeat() <= 0) {
            throw new BadRequestException("Fare per seat must be > 0");
        }

        // On create, availableSeats = totalSeats, enabled = true
        flight.setAvailableSeats(flight.getTotalSeats());
        flight.setEnabled(true);

        return flightRepository.save(flight);
    }

    @Override
    public Flight updateFlight(Long id, Flight flight) {
        Flight existing = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found"));

        if (flight.getDepartureTime() != null && flight.getArrivalTime() != null) {
            if (flight.getDepartureTime().isAfter(flight.getArrivalTime())) {
                throw new BadRequestException("Departure time must be before arrival time");
            }
        }

        // Update only relevant fields (you can extend this as needed)
        existing.setFlightNumber(flight.getFlightNumber());
        existing.setAirline(flight.getAirline());
        existing.setSourceAirport(flight.getSourceAirport());
        existing.setDestinationAirport(flight.getDestinationAirport());
        existing.setDepartureTime(flight.getDepartureTime());
        existing.setArrivalTime(flight.getArrivalTime());
        existing.setTotalSeats(flight.getTotalSeats());
        existing.setFarePerSeat(flight.getFarePerSeat());

        // If totalSeats changed, you may want to adjust availableSeats logic
        if (flight.getTotalSeats() != null) {
            // very simple: reset availableSeats to totalSeats if totalSeats reduced below current
            if (existing.getAvailableSeats() > existing.getTotalSeats()) {
                existing.setAvailableSeats(existing.getTotalSeats());
            }
        }

        return flightRepository.save(existing);
    }

    @Override
    public void deleteFlight(Long id) {
        Flight existing = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found"));
        flightRepository.delete(existing);
    }

    @Override
    public List<FlightResponseDto> searchFlights(FlightSearchRequest request) {
        // Start and end of the journeyDate
        LocalDate journeyDate = request.getJourneyDate();
        LocalDateTime startDateTime = journeyDate.atStartOfDay();
        LocalDateTime endDateTime = journeyDate.atTime(LocalTime.of(23, 59, 59));

        // Optional time range filters: "HH:mm"
        if (request.getDepartureTimeFrom() != null && !request.getDepartureTimeFrom().isBlank()) {
            try {
                LocalTime from = LocalTime.parse(request.getDepartureTimeFrom());
                startDateTime = journeyDate.atTime(from);
            } catch (Exception e) {
                throw new BadRequestException("Invalid departureTimeFrom format. Use 'HH:mm'");
            }
        }

        if (request.getDepartureTimeTo() != null && !request.getDepartureTimeTo().isBlank()) {
            try {
                LocalTime to = LocalTime.parse(request.getDepartureTimeTo());
                endDateTime = journeyDate.atTime(to);
            } catch (Exception e) {
                throw new BadRequestException("Invalid departureTimeTo format. Use 'HH:mm'");
            }
        }

        if (endDateTime.isBefore(startDateTime)) {
            throw new BadRequestException("departureTimeTo must be after departureTimeFrom");
        }

        List<Flight> flights = flightRepository
                .findBySourceAirportAndDestinationAirportAndDepartureTimeBetweenAndEnabledTrue(
                        request.getSourceAirport(),
                        request.getDestinationAirport(),
                        startDateTime,
                        endDateTime
                );

        // Optional airline filter in memory
        if (request.getAirline() != null && !request.getAirline().isBlank()) {
            String airlineFilter = request.getAirline().toLowerCase();
            flights = flights.stream()
                    .filter(f -> f.getAirline() != null &&
                            f.getAirline().toLowerCase().contains(airlineFilter))
                    .collect(Collectors.toList());
        }

        return flights.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    @Override
    public Flight enableDisableFlight(Long id, boolean enabled) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found"));
        flight.setEnabled(enabled);
        return flightRepository.save(flight);
    }

    private FlightResponseDto mapToDto(Flight flight) {
        FlightResponseDto dto = new FlightResponseDto();
        dto.setId(flight.getId());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setAirline(flight.getAirline());
        dto.setSourceAirport(flight.getSourceAirport());
        dto.setDestinationAirport(flight.getDestinationAirport());
        dto.setDepartureTime(flight.getDepartureTime());
        dto.setArrivalTime(flight.getArrivalTime());
        dto.setAvailableSeats(flight.getAvailableSeats());
        dto.setFarePerSeat(flight.getFarePerSeat());

        if (flight.getDepartureTime() != null && flight.getArrivalTime() != null) {
            long minutes = ChronoUnit.MINUTES.between(
                    flight.getDepartureTime(), flight.getArrivalTime());
            dto.setDurationMinutes(minutes);
        }

        return dto;
    }
}
