package com.abc.travels.flightbooking.util;

import com.abc.travels.flightbooking.model.Booking;

public class EmailNotificationService implements NotificationService {

    @Override
    public void sendBookingConfirmation(Booking booking) {
        System.out.println("EMAIL → Booking Confirmed: " + booking.getBookingId());
    }

    @Override
    public void sendCancellationNotification(Booking booking) {
        System.out.println("EMAIL → Booking Cancelled: " + booking.getBookingId());
    }
}
