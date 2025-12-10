package com.skylink.demo.service.impl;

import com.skylink.demo.dto.BookingRequest;
import com.skylink.demo.dto.BookingResponse;
import com.skylink.demo.dto.PassengerDto;
import com.skylink.demo.entity.*;
import com.skylink.demo.exception.BadRequestException;
import com.skylink.demo.exception.ResourceNotFoundException;
import com.skylink.demo.repository.BookingRepository;
import com.skylink.demo.repository.FlightRepository;
import com.skylink.demo.repository.PassengerRepository;
import com.skylink.demo.repository.UserRepository;
import com.skylink.demo.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;
    private final PassengerRepository passengerRepository;

    @Override
    @Transactional
    public BookingResponse createBooking(BookingRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Flight flight = flightRepository.findById(request.getFlightId())
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found"));

        if (!flight.isEnabled()) {
            throw new BadRequestException("Flight is disabled");
        }

        if (flight.getAvailableSeats() < request.getNumberOfSeats()) {
            throw new BadRequestException("Not enough seats available");
        }

        // Reduce seats
        flight.setAvailableSeats(flight.getAvailableSeats() - request.getNumberOfSeats());
        flightRepository.save(flight);

        double totalAmount = flight.getFarePerSeat() * request.getNumberOfSeats();

        Booking booking = Booking.builder()
                .pnr(generatePnr())
                .customer(user)
                .flight(flight)
                .numberOfSeats(request.getNumberOfSeats())
                .totalAmount(totalAmount)
                .status(Booking.Status.PENDING_PAYMENT)
                .bookingTime(LocalDateTime.now())
                .build();

        Booking savedBooking = bookingRepository.save(booking);

        if (request.getPassengers() != null && !request.getPassengers().isEmpty()) {
            List<Passenger> passengers = request.getPassengers().stream()
                    .map(dto -> Passenger.builder()
                            .fullName(dto.getFullName())
                            .age(dto.getAge())
                            .gender(dto.getGender())
                            .idProofType(dto.getIdProofType())
                            .idProofNumber(dto.getIdProofNumber())
                            .booking(savedBooking)
                            .build())
                    .collect(Collectors.toList());
            passengerRepository.saveAll(passengers);
            savedBooking.setPassengers(passengers);
        }

        return mapToBookingResponse(savedBooking);
    }

    private String generatePnr() {
        return "SKY" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    @Override
    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        return mapToBookingResponse(booking);
    }

    @Override
    public BookingResponse getBookingByPnr(String pnr) {
        Booking booking = bookingRepository.findByPnr(pnr)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));
        return mapToBookingResponse(booking);
    }

    @Override
    public List<BookingResponse> getBookingsForUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return bookingRepository.findByCustomer(user).stream()
                .map(this::mapToBookingResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public BookingResponse cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (booking.getStatus() == Booking.Status.CANCELLED) {
            throw new BadRequestException("Booking already cancelled");
        }

        booking.setStatus(Booking.Status.CANCELLED);

        // release seats
        Flight flight = booking.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() + booking.getNumberOfSeats());
        bookingRepository.save(booking);
        flightRepository.save(flight);

        return mapToBookingResponse(booking);
    }

    @Override
    @Transactional
    public BookingResponse confirmPayment(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        if (booking.getStatus() == Booking.Status.CANCELLED) {
            throw new BadRequestException("Cannot confirm payment for cancelled booking");
        }

        booking.setStatus(Booking.Status.CONFIRMED);
        bookingRepository.save(booking);

        return mapToBookingResponse(booking);
    }

    private BookingResponse mapToBookingResponse(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setBookingId(booking.getId());
        response.setPnr(booking.getPnr());
        response.setFlightNumber(booking.getFlight().getFlightNumber());
        response.setAirline(booking.getFlight().getAirline());
        response.setSourceAirport(booking.getFlight().getSourceAirport());
        response.setDestinationAirport(booking.getFlight().getDestinationAirport());
        response.setDepartureTime(booking.getFlight().getDepartureTime());
        response.setNumberOfSeats(booking.getNumberOfSeats());
        response.setTotalAmount(booking.getTotalAmount());
        response.setStatus(booking.getStatus().name());

        if (booking.getPassengers() != null) {
            List<PassengerDto> passengerDtos = booking.getPassengers().stream().map(p -> {
                PassengerDto dto = new PassengerDto();
                dto.setFullName(p.getFullName());
                dto.setAge(p.getAge());
                dto.setGender(p.getGender());
                dto.setIdProofType(p.getIdProofType());
                dto.setIdProofNumber(p.getIdProofNumber());
                return dto;
            }).collect(Collectors.toList());
            response.setPassengers(passengerDtos);
        }

        return response;
    }
}
