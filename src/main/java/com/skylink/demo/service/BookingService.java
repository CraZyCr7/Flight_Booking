package com.skylink.demo.service;

import com.skylink.demo.dto.BookingRequest;
import com.skylink.demo.dto.BookingResponse;

import java.util.List;

public interface BookingService {
    BookingResponse createBooking(BookingRequest request);
    BookingResponse getBookingById(Long id);
    BookingResponse getBookingByPnr(String pnr);
    List<BookingResponse> getBookingsForUser(Long userId);
    BookingResponse cancelBooking(Long bookingId);
    BookingResponse confirmPayment(Long bookingId); // mock payment
}
