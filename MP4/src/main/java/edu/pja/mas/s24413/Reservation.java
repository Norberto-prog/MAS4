package edu.pja.mas.s24413;

import java.time.LocalDate;

public class Reservation {
    private String guestName;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    public Reservation(String guestName, LocalDate checkInDate, LocalDate checkOutDate) {
        if (guestName == null || guestName.isEmpty()) throw new IllegalArgumentException("Guest name cannot be null or empty!");
        if (checkInDate == null || checkOutDate == null || checkInDate.isAfter(checkOutDate)) {
            throw new IllegalArgumentException("Invalid dates for the reservation!");
        }

        this.guestName = guestName;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public String getGuestName() {
        return guestName;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "guestName='" + guestName + '\'' +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                '}';
    }
}
