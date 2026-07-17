# Hotel Room Booking Console App

A console-based Hotel Room Booking system written in Core Java, demonstrating
object-oriented design, collections, file handling, and input validation
through a real-world business workflow.

## Table of Contents
- [Overview](#overview)
- [Problem Statement](#problem-statement)
- [Industry Relevance](#industry-relevance)
- [Java Concepts Used](#java-concepts-used)
- [Features](#features)
- [Architecture](#architecture)
- [Folder Structure](#folder-structure)
- [How to Run](#how-to-run)
- [Sample Menu](#sample-menu)
- [Sample Output](#sample-output)
- [Testing](#testing)
- [Limitations](#limitations)
- [Future Improvements](#future-improvements)
- [Learning Outcomes](#learning-outcomes)
- [Author](#author)

## Overview

This project simulates the core workflow of a hotel front desk: viewing
available rooms, searching by room type, booking a room for a guest,
generating a bill, storing booking history, and cancelling a booking.
It runs entirely in the terminal — no database or GUI required — which
keeps the focus on Java fundamentals: classes, collections, exceptions,
and file I/O.

**Simple explanation:** it's a digital version of a hotel reception desk
notebook — instead of writing bookings on paper, the app keeps track of
which rooms are free, calculates the bill automatically, and saves every
booking to a file so nothing is lost.

**Technical explanation:** a layered console application (model / service /
repository / main) where `HotelService` owns all business rules,
`FileManager` handles persistence to a flat text file, and `Main` is a thin
UI layer that only collects and validates input before delegating to the
service.

## Problem Statement

Manually tracking room availability, guest details, and billing on paper or
in spreadsheets is error-prone and slow, especially as the number of rooms
and bookings grows. This app solves that by automating availability
checks, bill calculation, and record-keeping in one place.

## Industry Relevance

The same booking-and-availability pattern used here powers real systems at:

- **Hotels & resorts** — front-desk reservation systems
- **Hostels** — bed/room allocation for budget travelers
- **Travel companies & OTAs** (Booking.com, MakeMyTrip, Airbnb) — inventory
  and reservation engines at massive scale
- **Property management systems (PMS)** — used by hotel chains to manage
  rooms, rates, and guests across properties

**Why Java, even in an AI-driven era:** Java remains a backbone of
enterprise and backend systems. Booking platforms still need reliable,
transactional backend services — inventory locking, payment processing,
audit trails — regardless of how much AI sits on top for recommendations
or chat support. Java's maturity with databases (JDBC), cloud deployment,
and large-scale concurrency make it a natural fit for exactly this kind of
system, and it integrates cleanly with AI/ML services exposed over REST
APIs when those features are added later.

## Java Concepts Used

| Concept | Where / Why |
|---|---|
| Classes & Objects | `Room`, `Guest`, `Booking` model the real-world entities |
| Encapsulation | All fields are private with getters; `Room`'s availability can only change through controlled methods |
| Collections (`ArrayList`) | Storing the list of rooms and booking history in `HotelService` |
| Methods & Constructors | Each class exposes a clear, minimal public API |
| Exception Handling | `IllegalArgumentException` is thrown for invalid bookings/cancellations and caught in `Main` for user-friendly messages |
| File Handling | `FileManager` reads/writes `data/bookings.txt` using `BufferedReader`/`BufferedWriter` |
| Date Handling | `java.time.LocalDate` and `ChronoUnit` compute nights stayed and validate date order |
| Input Validation | `Main` loops on bad input (non-numeric IDs, malformed dates) instead of crashing |
| Layered Design | model / service / repository / main separation keeps business logic testable and independent of the console UI |

## Features

**Implemented:**
- Main menu with 6 options
- View available rooms
- Search rooms by type (Single / Double / Deluxe / Suite)
- Book a room with guest details, date validation, and capacity checks
- Automatic bill calculation (nights × price/night)
- Auto-generated booking IDs (`BK0001`, `BK0002`, ...)
- View full booking history
- Cancel a booking (frees the room, updates the saved file)
- Persistent storage to `data/bookings.txt`
- Graceful exit

**Possible extensions** (not implemented, see [Future Improvements](#future-improvements)):
admin/customer login, payment simulation, discounts, JDBC/MySQL, Swing/JavaFX GUI.

## Architecture

```
Input                     Processing                        Output
-----                     ----------                         ------
Guest name       ─┐       Validate input           ┌──▶ Booking confirmation
Contact number   ─┤       Check room availability  │    Bill summary
Room type        ─┼──▶    Calculate nights/amount ─┼──▶ Available room list
Check-in date    ─┤       Generate booking ID       │    Cancellation result
Check-out date   ─┤       Update room status        │    Booking history
Guest count      ─┘       Store booking record      └──▶
```

**Class relationship**

```
Main ──uses──▶ HotelService ──uses──▶ FileManager
                    │
                    ├── manages List<Room>
                    └── manages List<Booking> ──has-a──▶ Guest, Room
```

**Booking flow**

```
Start ─▶ Main Menu ─▶ [Book a Room]
      ─▶ Show available rooms
      ─▶ Enter Room ID
      ─▶ Enter guest details
      ─▶ Enter check-in / check-out dates
      ─▶ Enter guest count
      ─▶ HotelService validates everything
      ─▶ Calculate nights × price = total
      ─▶ Generate booking ID, mark room unavailable
      ─▶ Save to file
      ─▶ Show confirmation + bill
```

## Folder Structure

```
Hotel-Room-Booking-Console-App/
│
├── src/
│   ├── model/
│   │   ├── Room.java
│   │   ├── Guest.java
│   │   └── Booking.java
│   ├── service/
│   │   └── HotelService.java
│   ├── repository/
│   │   └── FileManager.java
│   └── main/
│       └── Main.java
├── data/
│   └── bookings.txt        # generated/updated at runtime
├── outputs/                 # sample console output captures
├── screenshots/              # screenshots for GitHub proof
├── docs/
│   ├── INTERVIEW_PREP.md
│   └── TESTING.md
├── README.md
└── .gitignore
```

## How to Run

### Command line
```bash
cd Hotel-Room-Booking-Console-App
mkdir -p bin
javac -d bin src/model/*.java src/repository/*.java src/service/*.java src/main/*.java
java -cp bin main.Main
```
Run the `java` command from the project root so the relative path
`data/bookings.txt` resolves correctly.

### IntelliJ IDEA
1. **File → New → Project from Existing Sources**, select the project folder.
2. Mark `src` as the **Sources Root** (right-click → Mark Directory as → Sources Root).
3. Open `src/main/Main.java` and click **Run**.

### Eclipse
1. **File → New → Java Project**, uncheck "use default location", point to the folder.
2. Right-click `src` → **Build Path → Use as Source Folder** if not detected automatically.
3. Right-click `Main.java` → **Run As → Java Application**.

**Common errors**
- `Error: Could not find or load main class main.Main` → make sure you compiled with `-d bin` and run with `-cp bin`.
- Booking file not updating → run `java` from the project root, not from inside `bin/`.

## Sample Menu

```
=========================================
   WELCOME TO JAVA HOTEL BOOKING SYSTEM
=========================================

----------------- MAIN MENU -----------------
1. View Available Rooms
2. Search Rooms by Type
3. Book a Room
4. View Booking History
5. Cancel Booking
6. Exit
-----------------------------------------------
Enter your choice:
```

## Sample Output

```
--- Book a Room ---
Room #101 | Single  | Rs.1500.00/night | Max Guests: 1  | AVAILABLE
Room #201 | Double  | Rs.2500.00/night | Max Guests: 2  | AVAILABLE
...
Enter the Room ID you want to book: 201
Enter guest name: Aarav Sharma
Enter phone number: 9876543210
Enter email: aarav@example.com
Enter check-in date (yyyy-MM-dd): 2026-08-10
Enter check-out date (yyyy-MM-dd): 2026-08-13
Enter number of guests: 2

Booking Confirmed!
---------------------------------
Booking ID : BK0001
Guest      : Aarav Sharma (Phone: 9876543210, Email: aarav@example.com)
Room       : #201 (Double)
Check-in   : 2026-08-10
Check-out  : 2026-08-13
Nights     : 3
Total Bill : Rs.7500.00
Status     : CONFIRMED
```

See `docs/TESTING.md` for the full manual test matrix.

## Limitations

- Data is stored in a plain text file, not a real database — not safe for
  concurrent multi-user access.
- No authentication/login (single operator use).
- No real payment processing (simulation only, if added).
- Room inventory is hard-coded at startup rather than configurable.

## Future Improvements

- Add admin and customer login roles
- Add JDBC + MySQL for real persistence
- Add a Swing or JavaFX GUI
- Add discount/coupon logic and payment simulation
- Add JUnit test suite

## Learning Outcomes

Building this project reinforced:
- Structuring a Java app into model/service/repository/UI layers
- Using `ArrayList` to manage collections of domain objects
- Validating user input defensively instead of trusting it
- Reading/writing files safely with try-with-resources
- Working with `LocalDate` for real date arithmetic
- Designing a clean, minimal public API between classes

## Author

Built as a Java course portfolio project.
