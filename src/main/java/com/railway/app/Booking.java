package com.railway.app;

import java.time.LocalDate;

public class Booking {
    private String bookingId;
    private Train train;
    private String passengerName;
    private LocalDate bookingDate;

    public Booking(String bookingId, Train train, String passengerName, LocalDate bookingDate) {
        this.bookingId = bookingId;
        this.train = train;
        this.passengerName = passengerName;
        this.bookingDate = bookingDate;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", train=" + train +
                ", passengerName='" + passengerName + '\'' +
                ", bookingDate=" + bookingDate +
                '}';
    }
}