package com.abc.travels.flightbooking.util;

import com.abc.travels.flightbooking.model.Booking;

public interface NotificationService {
    void sendBookingConfirmation(Booking booking);
    void sendCancellationNotification(Booking booking);
}
