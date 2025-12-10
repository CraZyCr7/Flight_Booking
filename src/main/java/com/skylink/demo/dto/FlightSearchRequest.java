package com.skylink.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class FlightSearchRequest {

    @NotBlank
    private String sourceAirport;

    @NotBlank
    private String destinationAirport;

    @NotNull
    private LocalDate journeyDate;

    // Optional filters
    private String airline;
    private String departureTimeFrom; // "HH:mm"
    private String departureTimeTo;   // "HH:mm"
}
