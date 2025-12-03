package com.abc.travels.flightbooking.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import com.abc.travels.flightbooking.model.enums.BookingStatus;

public class Booking {

    private String bookingId;
    private Flight flight;
    private List<Passenger> passengerList;
    private LocalDateTime bookingDate;
    private LocalDate travelDate;
    private double totalAmount;
    private BookingStatus status;

    // --- GETTERS & SETTERS ---

    public String getBookingId() {   // MUST exist exactly like this
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public List<Passenger> getPassengerList() {
        return passengerList;
    }

    public void setPassengerList(List<Passenger> passengerList) {
        this.passengerList = passengerList;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", flight=" + flight +
                ", passengerList=" + passengerList +
                ", bookingDate=" + bookingDate +
                ", travelDate=" + travelDate +
                ", totalAmount=" + totalAmount +
                ", status=" + status +
                '}';
    }
}
