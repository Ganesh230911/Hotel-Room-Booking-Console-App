package service;

import model.Booking;
import model.Guest;
import model.Room;
import repository.FileManager;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

/**
 * Core business logic layer: room availability, booking creation,
 * bill calculation, cancellation, and history lookup.
 * Main.java (the console UI) only talks to this class - it never
 * touches Room/Booking/FileManager internals directly.
 */
public class HotelService {

    private final List<Room> rooms;
    private final List<Booking> bookings;
    private final FileManager fileManager;
    private int bookingCounter;

    public HotelService(FileManager fileManager) {
        this.fileManager = fileManager;
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.bookingCounter = 1;
        seedRooms();
    }

    /** Pre-loads a fixed set of rooms so the app has data to demo immediately. */
    private void seedRooms() {
        rooms.add(new Room(101, "Single", 1500.00, 1));
        rooms.add(new Room(102, "Single", 1500.00, 1));
        rooms.add(new Room(201, "Double", 2500.00, 2));
        rooms.add(new Room(202, "Double", 2500.00, 2));
        rooms.add(new Room(301, "Deluxe", 4000.00, 3));
        rooms.add(new Room(302, "Deluxe", 4000.00, 3));
        rooms.add(new Room(401, "Suite", 7000.00, 4));
    }

    public List<Room> getAllRooms() {
        return rooms;
    }

    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room r : rooms) {
            if (r.isAvailable()) available.add(r);
        }
        return available;
    }

    public List<Room> searchByType(String type) {
        List<Room> matches = new ArrayList<>();
        for (Room r : rooms) {
            if (r.isAvailable() && r.getRoomType().equalsIgnoreCase(type)) {
                matches.add(r);
            }
        }
        return matches;
    }

    private Room findRoomById(int roomId) {
        for (Room r : rooms) {
            if (r.getRoomId() == roomId) return r;
        }
        return null;
    }

    /**
     * Creates a booking after validating room availability, dates, and
     * guest count against room capacity.
     *
     * @throws IllegalArgumentException with a user-facing message on any validation failure
     */
    public Booking createBooking(int roomId, Guest guest, LocalDate checkIn,
                                  LocalDate checkOut, int guestCount) {
        Room room = findRoomById(roomId);
        if (room == null) {
            throw new IllegalArgumentException("No room exists with ID " + roomId + ".");
        }
        if (!room.isAvailable()) {
            throw new IllegalArgumentException("Room #" + roomId + " is already booked.");
        }
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date.");
        }
        if (guestCount < 1 || guestCount > room.getMaxCapacity()) {
            throw new IllegalArgumentException(
                    "Guest count must be between 1 and " + room.getMaxCapacity() + " for this room.");
        }
        if (guest.getName() == null || guest.getName().isBlank()) {
            throw new IllegalArgumentException("Guest name cannot be empty.");
        }

        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);
        double total = nights * room.getPricePerNight();

        String bookingId = generateBookingId();
        Booking booking = new Booking(bookingId, guest, room, checkIn, checkOut, nights, total);

        room.setAvailable(false);
        bookings.add(booking);
        fileManager.appendBooking(booking);

        return booking;
    }

    private String generateBookingId() {
        return String.format("BK%04d", bookingCounter++);
    }

    public List<Booking> getBookingHistory() {
        return bookings;
    }

    private Booking findBookingById(String bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId)) return b;
        }
        return null;
    }

    /**
     * Cancels a booking: marks it CANCELLED, frees up the room again,
     * and rewrites the data file so the change persists.
     */
    public Booking cancelBooking(String bookingId) {
        Booking booking = findBookingById(bookingId);
        if (booking == null) {
            throw new IllegalArgumentException("No booking found with ID " + bookingId + ".");
        }
        if (booking.getStatus().equals("CANCELLED")) {
            throw new IllegalArgumentException("Booking " + bookingId + " is already cancelled.");
        }

        booking.setStatus("CANCELLED");
        booking.getRoom().setAvailable(true);
        persistAllBookings();

        return booking;
    }

    /** Rewrites the whole data file to reflect current in-memory booking statuses. */
    private void persistAllBookings() {
        List<String> lines = new ArrayList<>();
        for (Booking b : bookings) {
            lines.add(b.toFileLine());
        }
        fileManager.rewriteAll(lines);
    }
}
