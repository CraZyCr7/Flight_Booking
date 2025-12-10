package com.skylink.demo.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FlightResponseDto {

    private Long id;
    private String flightNumber;
    private String airline;
    private String sourceAirport;
    private String destinationAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Integer availableSeats;
    private Double farePerSeat;
    private Long durationMinutes;
}
