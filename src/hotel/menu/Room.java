package hotel.menu; // Declares this class is part of the assignment2 package

import java.io.Serializable; // For enabling serialization (saving/loading objects)
import java.util.HashMap; // For storing bookings with day → booking ID mapping

// Room class represents a hotel room; it supports booking and cancellation tracking
public class Room implements Serializable {
    private static final long serialVersionUID = 1L; // Version ID for serialization compatibility

    private int roomNumber; // Unique identifier for the room
    private RoomType roomType; // Type of room (BASIC, DELUXE, EXECUTIVE)
    private HashMap<Integer, Integer> bookings; // Map of day number → booking ID

    // Constructor to initialize room number, type, and an empty booking map
    public Room(int roomNumber, RoomType roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.bookings = new HashMap<>(); // No bookings initially
    }

    // Getter for room number
    public int getRoomNumber() {
        return roomNumber;
    }

    // Getter for room type
    public RoomType getRoomType() {
        return roomType;
    }

    // Check if the room is available for all days in the requested range
    public boolean isAvailable(int startDay, int duration) {
        for (int i = 0; i < duration; i++) {
            if (bookings.containsKey(startDay + i)) {
                return false; // At least one day is already booked
            }
        }
        return true; // All days are free
    }

    // Book the room by assigning the booking ID to each day in the requested range
    public void book(int startDay, int duration, int bookingID) {
        for (int i = 0; i < duration; i++) {
            bookings.put(startDay + i, bookingID); // Mark each day as booked
        }
    }

    // Cancel a booking by removing each day in the given range from the map
    public void cancel(int startDay, int duration) {
        for (int i = 0; i < duration; i++) {
            bookings.remove(startDay + i); // Unmark booked days
        }
    }

    // Check if the room is booked on a specific day
    public boolean isBookedOn(int day) {
        return bookings.containsKey(day); // Returns true if booked
    }

    // Get the booking ID associated with a particular day
    public Integer getBookingIdForDay(int day) {
        return bookings.get(day); // Returns the booking ID (or null if not booked)
    }
}
