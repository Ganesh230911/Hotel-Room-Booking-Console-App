# Interview Preparation

## 1. Explain your project.
This is a console-based Hotel Room Booking System built in Core Java. It
lets a user view available rooms, search by room type, book a room after
validating guest details and dates, automatically calculate the bill,
store booking history to a file, and cancel bookings. It's structured in
layers — model classes for Room/Guest/Booking, a HotelService for business
logic, a FileManager for persistence, and a Main class for the console UI
— so the logic isn't tangled up with the input/output code.

## 2. Why did you separate the code into model, service, repository, and main packages?
To follow separation of concerns: model classes only hold data,
HotelService only holds business rules, FileManager only handles reading
and writing files, and Main only handles user interaction. This makes each
piece easier to test, reuse, and reason about independently — for example
I could swap the console UI for a GUI without touching HotelService at all.

## 3. How does your app calculate the total bill?
It uses `java.time.LocalDate` and `ChronoUnit.DAYS.between()` to compute
the number of nights between check-in and check-out, then multiplies that
by the room's price per night.

## 4. How do you handle invalid user input?
Two ways: input parsing loops in `Main` (e.g. `readInt`/`readDate` keep
re-prompting until the input is valid), and business-rule validation in
`HotelService` (e.g. checking dates are in order, guest count fits room
capacity, room exists and is available) which throws
`IllegalArgumentException` with a clear message that `Main` catches and
displays.

## 5. How is booking data persisted between runs?
`FileManager` writes each booking as a pipe-delimited line to
`data/bookings.txt`, appending new bookings and rewriting the whole file
when a booking's status changes (e.g. on cancellation).

## 6. What would you change to support multiple concurrent users?
Move from a flat file to a real database (e.g. MySQL via JDBC) with
transactions to prevent two users from booking the same room at once, and
add proper locking or optimistic concurrency control around availability
checks.

## 7. Why did you use ArrayList instead of an array for rooms and bookings?
`ArrayList` grows dynamically, so I don't need to know the number of
rooms or bookings ahead of time, and it comes with convenient methods
(iteration, searching) that plain arrays don't offer as cleanly.

## 8. How would you add an admin/customer login feature?
Add a `User` class with a role field (ADMIN/CUSTOMER), a simple
authentication check at startup, and gate certain menu options (like
viewing all bookings or cancelling any booking) behind the ADMIN role.

## 9. What's the difference between the booking's status field and the room's availability field?
`Booking.status` tracks the lifecycle of a specific transaction
(CONFIRMED/CANCELLED) and is kept forever as a historical record. `Room
.available` is the current real-time state of that room and gets flipped
back to `true` whenever the associated booking is cancelled.

## 10. What are the current limitations of this project, and how would you address them in production?
It's single-user, file-based, and has no authentication or real payment
processing. In production I'd add a real database with transactions, user
authentication, input sanitization against injection if exposed via a web
API, and a proper test suite (JUnit) to guard against regressions as the
system grows.
