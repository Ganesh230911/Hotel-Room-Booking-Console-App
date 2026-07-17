package repository;

import model.Booking;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles reading and writing booking records to a flat text file
 * (data/bookings.txt) so booking history survives across runs.
 *
 * Each line in the file is one booking, pipe-delimited
 * (see Booking#toFileLine). This is intentionally simple (no DB)
 * so the project stays "Core Java" — see Booking.java for the format.
 */
public class FileManager {

    private final String filePath;

    public FileManager(String filePath) {
        this.filePath = filePath;
        ensureFileExists();
    }

    private void ensureFileExists() {
        File file = new File(filePath);
        File parent = file.getParentFile();
        try {
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Warning: could not initialize data file - " + e.getMessage());
        }
    }

    /** Appends a single booking record as a new line. */
    public void appendBooking(Booking booking) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(booking.toFileLine());
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving booking to file: " + e.getMessage());
        }
    }

    /** Reads every line of the data file as-is (raw pipe-delimited records). */
    public List<String> loadAllLines() {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading booking file: " + e.getMessage());
        }
        return lines;
    }

    /**
     * Rewrites the entire file with the given lines.
     * Used after a cancellation to persist the updated status.
     */
    public void rewriteAll(List<String> lines) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error updating booking file: " + e.getMessage());
        }
    }
}
