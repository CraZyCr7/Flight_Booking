package com.abc.travels.flightbooking.util;

import com.abc.travels.flightbooking.model.Flight;

public interface FareCalculator {
    double calculateFare(Flight flight, int count);
}
