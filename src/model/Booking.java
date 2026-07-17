package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single booking transaction linking a Guest to a Room
 * for a date range, with the computed bill and current status.
 */
public class Booking {

    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final String bookingId;
    private final Guest guest;
    private final Room room;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final long nights;
    private final double totalAmount;
    private String status; // CONFIRMED, CANCELLED

    public Booking(String bookingId, Guest guest, Room room, LocalDate checkIn,
                    LocalDate checkOut, long nights, double totalAmount) {
        this.bookingId = bookingId;
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.nights = nights;
        this.totalAmount = totalAmount;
        this.status = "CONFIRMED";
    }

    public String getBookingId() {
        return bookingId;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public long getNights() {
        return nights;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /** One line, pipe-delimited — used for saving to the booking history file. */
    public String toFileLine() {
        return String.join("|",
                bookingId,
                guest.getName(),
                guest.getPhone(),
                guest.getEmail(),
                String.valueOf(room.getRoomId()),
                room.getRoomType(),
                checkIn.format(DATE_FORMAT),
                checkOut.format(DATE_FORMAT),
                String.valueOf(nights),
                String.format("%.2f", totalAmount),
                status
        );
    }

    @Override
    public String toString() {
        return String.format(
                "Booking ID : %s%n" +
                "Guest      : %s%n" +
                "Room       : #%d (%s)%n" +
                "Check-in   : %s%n" +
                "Check-out  : %s%n" +
                "Nights     : %d%n" +
                "Total Bill : Rs.%.2f%n" +
                "Status     : %s",
                bookingId, guest, room.getRoomId(), room.getRoomType(),
                checkIn.format(DATE_FORMAT), checkOut.format(DATE_FORMAT),
                nights, totalAmount, status);
    }
}
