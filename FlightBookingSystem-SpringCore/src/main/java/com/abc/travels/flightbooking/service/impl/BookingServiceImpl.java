package com.abc.travels.flightbooking.service.impl;

import com.abc.travels.flightbooking.dao.BookingDAO;
import com.abc.travels.flightbooking.dao.FlightDAO;
import com.abc.travels.flightbooking.model.*;
import com.abc.travels.flightbooking.model.enums.BookingStatus;
import com.abc.travels.flightbooking.service.BookingService;
import com.abc.travels.flightbooking.util.FareCalculator;
import com.abc.travels.flightbooking.util.NotificationService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class BookingServiceImpl implements BookingService {

    private final BookingDAO bookingDAO;
    private final FlightDAO flightDAO;
    private final FareCalculator fareCalculator;

    private NotificationService notificationService;

    public BookingServiceImpl(BookingDAO bookingDAO,
                              FlightDAO flightDAO,
                              FareCalculator fareCalculator) {

        this.bookingDAO = bookingDAO;
        this.flightDAO = flightDAO;
        this.fareCalculator = fareCalculator;
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public Booking createBooking(Flight flight,
                                 List<Passenger> passengers,
                                 LocalDate travelDate) {

        int seats = passengers.size();

        if (flight.getAvailableSeats() < seats)
            throw new RuntimeException("Not enough seats!");

        flight.setAvailableSeats(flight.getAvailableSeats() - seats);
        flightDAO.updateFlight(flight);

        Booking booking = new Booking();
        booking.setBookingId(UUID.randomUUID().toString());
        booking.setFlight(flight);
        booking.setPassengerList(passengers);
        booking.setBookingDate(LocalDateTime.now());
        booking.setTravelDate(travelDate);
        booking.setStatus(BookingStatus.CONFIRMED);
        booking.setTotalAmount(fareCalculator.calculateFare(flight, seats));

        bookingDAO.saveBooking(booking);

        if (notificationService != null)
            notificationService.sendBookingConfirmation(booking);

        return booking;
    }

    @Override
    public Booking getBooking(String id) {
        return bookingDAO.getBookingById(id);
    }

    @Override
    public Booking cancelBooking(String id) {

        Booking booking = bookingDAO.getBookingById(id);

        if (booking == null)
            throw new RuntimeException("Booking not found");

        if (booking.getStatus() == BookingStatus.CANCELLED)
            throw new RuntimeException("Already cancelled!");

        booking.setStatus(BookingStatus.CANCELLED);

        Flight flight = booking.getFlight();
        int seats = booking.getPassengerList().size();
        flight.setAvailableSeats(flight.getAvailableSeats() + seats);

        flightDAO.updateFlight(flight);
        bookingDAO.updateBooking(booking);

        if (notificationService != null)
            notificationService.sendCancellationNotification(booking);

        return booking;
    }
}
