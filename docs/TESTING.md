# Testing Strategy

## Manual Test Cases

| # | Test Case | Input | Expected Result |
|---|---|---|---|
| 1 | Valid room booking | Available room ID, valid dates, guest count within capacity | Booking confirmed, room marked unavailable, bill correct |
| 2 | Book an unavailable room | Room ID already booked | "Room #X is already booked." — no booking created |
| 3 | Invalid room type search | e.g. "Penthouse" | "No available rooms found for that type." |
| 4 | Invalid date format | "10-08-2026" instead of "2026-08-10" | Re-prompts until a valid `yyyy-MM-dd` date is entered |
| 5 | Checkout before check-in | Check-out earlier than check-in | "Check-out date must be after check-in date." |
| 6 | Guest count above capacity | e.g. 5 guests in a 2-capacity room | "Guest count must be between 1 and 2 for this room." |
| 7 | Booking cancellation | Valid, active booking ID | Booking marked CANCELLED, room becomes AVAILABLE again |
| 8 | Invalid booking ID on cancel | Non-existent ID, e.g. "BK9999" | "No booking found with ID BK9999." |
| 9 | Empty guest name | Blank input for name | "Guest name cannot be empty." |
| 10 | Re-cancel an already-cancelled booking | Booking ID that was already cancelled | "Booking BKxxxx is already cancelled." |
| 11 | Non-numeric menu choice | e.g. "abc" at the main menu | "Please enter a valid whole number." — re-prompts |
| 12 | Room becomes available after cancellation | Book room #101, cancel it, then view available rooms | Room #101 appears in the available list again |

## Optional JUnit Test Ideas

If extending to JUnit, focus tests on `HotelService` (the business logic
layer), not `Main` (console I/O is hard to unit test):

```java
@Test
void createBooking_shouldThrow_whenCheckOutBeforeCheckIn() {
    HotelService service = new HotelService(new FileManager("test-data.txt"));
    Guest guest = new Guest("Test Guest", "0000000000", "test@example.com");
    assertThrows(IllegalArgumentException.class, () ->
        service.createBooking(101, guest, LocalDate.of(2026, 8, 10), LocalDate.of(2026, 8, 5), 1)
    );
}

@Test
void cancelBooking_shouldMakeRoomAvailableAgain() {
    HotelService service = new HotelService(new FileManager("test-data.txt"));
    Guest guest = new Guest("Test Guest", "0000000000", "test@example.com");
    Booking booking = service.createBooking(101, guest, LocalDate.of(2026, 8, 10), LocalDate.of(2026, 8, 12), 1);
    service.cancelBooking(booking.getBookingId());
    boolean isAvailableAgain = service.getAvailableRooms().stream()
        .anyMatch(r -> r.getRoomId() == 101);
    assertTrue(isAvailableAgain);
}
```
