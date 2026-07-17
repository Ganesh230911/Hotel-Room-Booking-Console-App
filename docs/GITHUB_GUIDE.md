# GitHub Strategy & Proof-Building Plan

## Repository Setup

- **Repository name:** `hotel-room-booking-console-app`
- **Description:** "A Core Java console application simulating a hotel room booking system — OOP design, file-based persistence, and input validation."
- **Suggested tags/topics:** `java`, `oop`, `console-application`, `file-handling`, `java-project`, `hotel-management-system`, `student-project`, `portfolio-project`
- Add the `.gitignore` provided (excludes `bin/`, `*.class`, IDE files).
- Commit the `data/bookings.txt` file with a few **sample** bookings only —
  never real/personal guest data.
- Do **not** commit IDE-specific files (`.idea/`, `.classpath`, `.settings/`) — the `.gitignore` handles this.

## Commit Message Style

Use short, present-tense, descriptive messages, e.g.:
- `Add Room, Guest, and Booking model classes`
- `Implement HotelService booking and cancellation logic`
- `Add file-based persistence with FileManager`
- `Add console menu and input validation in Main`
- `Add README, testing notes, and interview prep docs`

## Day-Wise Proof Plan

| Day | Focus | Files to Commit | Commit Message | Proof to Capture |
|---|---|---|---|---|
| 1 | Project setup & class design | `Room.java`, `Guest.java`, `Booking.java`, folder structure, `.gitignore` | "Add project structure and model classes" | Screenshot of folder structure |
| 2 | Room & guest modules | Finalized `Room.java`, `Guest.java` | "Complete Room and Guest model logic" | Console output of room list (via a temporary test in `main`) |
| 3 | Availability & booking logic | `HotelService.java` (booking + search methods) | "Implement room search and booking creation" | Screenshot of a successful booking in the console |
| 4 | Billing & cancellation | Bill calculation + `cancelBooking` in `HotelService.java` | "Add bill calculation and cancellation logic" | Screenshot of bill summary and cancellation confirmation |
| 5 | File handling & history | `FileManager.java`, booking history view in `Main.java` | "Add booking persistence and history view" | Screenshot of `data/bookings.txt` contents |
| 6 | Testing & bug fixes | Any fixes found while testing | "Fix validation edge cases found during testing" | Screenshot of `docs/TESTING.md` test matrix |
| 7 | Documentation | `README.md`, `docs/INTERVIEW_PREP.md`, `docs/TESTING.md`, `docs/GITHUB_GUIDE.md` | "Add README and project documentation" | Screenshot of rendered README on GitHub |

## Screenshot / Proof Checklist

Capture and save under `screenshots/`:
- [ ] Project folder structure (IDE or `tree` output)
- [ ] Main menu on launch
- [ ] Available room list
- [ ] Room search by type output
- [ ] Guest detail input prompts
- [ ] Booking confirmation screen
- [ ] Bill summary
- [ ] Booking history view
- [ ] Cancellation confirmation
- [ ] Contents of `data/bookings.txt` after a few bookings
- [ ] GitHub repository homepage
- [ ] Rendered README preview on GitHub

## Virtual Simulation Walkthrough

Run through this exact sequence once and capture screenshots at each step:

1. Launch the app → menu appears
2. Choose `1` → view available rooms (all 7 rooms shown)
3. Choose `2` → search "Deluxe" → 2 rooms shown
4. Choose `3` → book Room `201`:
   - Name: `Aarav Sharma`, Phone: `9876543210`, Email: `aarav@example.com`
   - Check-in: `2026-08-10`, Check-out: `2026-08-13`, Guests: `2`
   - Expect: `BK0001`, 3 nights, Rs.7500.00 total
5. Choose `1` again → confirm Room `201` no longer appears as available
6. Choose `4` → view booking history → `BK0001` shown as `CONFIRMED`
7. Choose `5` → cancel `BK0001`
8. Choose `1` → confirm Room `201` is available again
9. Choose `6` → exit
10. Open `data/bookings.txt` → confirm the record shows `CANCELLED`
