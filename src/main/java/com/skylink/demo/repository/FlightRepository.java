package com.skylink.demo.repository;

import com.skylink.demo.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {

    List<Flight> findBySourceAirportAndDestinationAirportAndDepartureTimeBetweenAndEnabledTrue(
            String sourceAirport,
            String destinationAirport,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    );
}
