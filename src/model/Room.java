package model;

/**
 * Represents a hotel room.
 * Holds static info (id, type, price, capacity) plus a mutable
 * availability flag that the service layer updates on booking/cancellation.
 */
public class Room {

    private final int roomId;
    private final String roomType;     // Single, Double, Deluxe, Suite
    private final double pricePerNight;
    private final int maxCapacity;
    private boolean available;

    public Room(int roomId, String roomType, double pricePerNight, int maxCapacity) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.maxCapacity = maxCapacity;
        this.available = true; // every room starts as available
    }

    public int getRoomId() {
        return roomId;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("Room #%-3d | %-7s | Rs.%-8.2f/night | Max Guests: %-2d | %s",
                roomId, roomType, pricePerNight, maxCapacity,
                available ? "AVAILABLE" : "BOOKED");
    }
}
