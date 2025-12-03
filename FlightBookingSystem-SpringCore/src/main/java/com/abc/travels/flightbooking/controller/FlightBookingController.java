package com.abc.travels.flightbooking.controller;

import com.abc.travels.flightbooking.model.*;
import com.abc.travels.flightbooking.service.BookingService;
import com.abc.travels.flightbooking.service.FlightService;

import java.time.LocalDate;
import java.util.*;

public class FlightBookingController {

    private final FlightService flightService;
    private final BookingService bookingService;
    private final Scanner scanner = new Scanner(System.in);

    public FlightBookingController(FlightService flightService,
                                   BookingService bookingService) {
        this.flightService = flightService;
        this.bookingService = bookingService;
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Flight Booking System ===");
            System.out.println("1. Search Flights");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int ch = Integer.parseInt(scanner.nextLine());

            switch (ch) {
                case 1 -> searchFlights();
                case 2 -> bookTicket();
                case 3 -> viewBooking();
                case 4 -> cancelBooking();
                case 5 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void searchFlights() {
        System.out.print("Source: ");
        String src = scanner.nextLine();

        System.out.print("Destination: ");
        String dest = scanner.nextLine();

        System.out.print("Travel Date (yyyy-MM-dd): ");
        LocalDate travelDate = LocalDate.parse(scanner.nextLine());

        List<Flight> flights =
                flightService.searchFlights(src, dest, travelDate);

        if (flights.isEmpty()) {
            System.out.println("No flights found!");
        } else {
            flights.forEach(System.out::println);
        }
    }

    private void bookTicket() {
        System.out.print("Enter Flight ID: ");
        String flightId = scanner.nextLine();

        Flight flight = flightService.getFlightDetails(flightId);

        if (flight == null) {
            System.out.println("Invalid Flight ID!");
            return;
        }

        System.out.print("Passengers Count: ");
        int count = Integer.parseInt(scanner.nextLine());

        List<Passenger> passengers = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            Passenger p = new Passenger();
            System.out.println("\nPassenger " + (i+1));

            System.out.print("Name: ");
            p.setName(scanner.nextLine());

            System.out.print("Age: ");
            p.setAge(Integer.parseInt(scanner.nextLine()));

            System.out.print("Gender: ");
            p.setGender(scanner.nextLine());

            System.out.print("Contact Number: ");
            p.setContactNumber(scanner.nextLine());

            System.out.print("Email: ");
            p.setEmail(scanner.nextLine());

            passengers.add(p);
        }

        Booking booking =
                bookingService.createBooking(flight, passengers, LocalDate.now());

        System.out.println("\nBooking Successful!");
        System.out.println("Booking ID: " + booking.getBookingId());
    }

    private void viewBooking() {
        System.out.print("Enter Booking ID: ");
        Booking booking = bookingService.getBooking(scanner.nextLine());
        System.out.println(booking);
    }

    private void cancelBooking() {
        System.out.print("Enter Booking ID: ");
        Booking booking = bookingService.cancelBooking(scanner.nextLine());
        System.out.println("Booking Cancelled Successfully!");
    }
}
