package com.skylink.demo.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class BookingResponse {

    private Long bookingId;
    private String pnr;
    private String flightNumber;
    private String airline;
    private String sourceAirport;
    private String destinationAirport;
    private LocalDateTime departureTime;
    private Integer numberOfSeats;
    private Double totalAmount;
    private String status;
    private List<PassengerDto> passengers;
}
