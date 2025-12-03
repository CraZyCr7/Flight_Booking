package com.abc.travels.flightbooking.util;

import com.abc.travels.flightbooking.model.Flight;

public class DefaultFareCalculator implements FareCalculator {

    @Override
    public double calculateFare(Flight flight, int seats) {
        return flight.getBaseFare() * seats;
    }
}
