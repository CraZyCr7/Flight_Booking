package com.skylink.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class BookingRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long flightId;

    @NotNull
    @Min(1)
    private Integer numberOfSeats;

    private List<PassengerDto> passengers;
}
