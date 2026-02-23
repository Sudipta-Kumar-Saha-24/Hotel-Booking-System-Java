package hotel.menu; // Declares this class is part of the assignment2 package

import hotel.guests.*;
import hotel.utils.Offer;

import java.io.Serializable; // Enables object saving/loading
import java.util.ArrayList; // Imports ArrayList class for list management

// Hotel class manages rooms, bookings, guests, and businesses
public class Hotel implements Serializable {
    private static final long serialVersionUID = 1L; // Version ID for serialization compatibility

    private ArrayList<Room> rooms; // List of hotel rooms
    private ArrayList<Booking> bookings; // List of bookings
    private ArrayList<Guest> guests; // List of guests (both general and business)
    private ArrayList<Business> businesses; // List of businesses

    // Constructor initializes lists and creates 3 rooms of each type
    public Hotel() {
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
        guests = new ArrayList<>();
        businesses = new ArrayList<>();

        // Adding 3 rooms of each type: BASIC, DELUXE, EXECUTIVE
        for (int i = 1; i <= 3; i++) {
            rooms.add(new Room(i, RoomType.BASIC));        // Rooms 1-3: BASIC
            rooms.add(new Room(i + 3, RoomType.DELUXE));   // Rooms 4-6: DELUXE
            rooms.add(new Room(i + 6, RoomType.EXECUTIVE));// Rooms 7-9: EXECUTIVE
        }
    }

    // Get list of rooms
    public ArrayList<Room> getRooms() {
        return rooms;
    }

    // Get list of bookings
    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    // Get list of guests
    public ArrayList<Guest> getGuests() {
        return guests;
    }

    // Get list of businesses
    public ArrayList<Business> getBusinesses() {
        return businesses;
    }

    // Add a guest to the list
    public void addGuest(Guest guest) {
        guests.add(guest);
    }

    // Add a booking and assign it to the room's booking schedule
    public void addBooking(Booking booking) {
        bookings.add(booking);
        booking.getRoom().book(booking.getStartDay(), booking.getDuration(), booking.getBookingId());
    }

    // Cancel a booking by ID and remove it from lists and room schedule
    public void cancelBooking(int bookingId) {
        Booking toCancel = null;
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                b.getRoom().cancel(b.getStartDay(), b.getDuration()); // Remove from room
                toCancel = b;
                break;
            }
        }
        if (toCancel != null) {
            bookings.remove(toCancel); // Remove from bookings list
        }
    }

    // Find a booking by ID
    public Booking findBookingById(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                return b;
            }
        }
        return null; // Not found
    }

    // Find an available room of a preferred type for given dates
    public Room findAvailableRoom(RoomType preferredType, int startDay, int duration) {
        for (Room room : rooms) {
            if (room.getRoomType() == preferredType && room.isAvailable(startDay, duration)) {
                return room;
            }
        }
        return null; // No room found
    }

    // Fallback search: find any room of same or lower type that is available
    public Room findFallbackRoom(RoomType preferredType, int startDay, int duration) {
        RoomType[] types = RoomType.values();
        for (RoomType t : types) {
            if (t.ordinal() > preferredType.ordinal()) continue; // Skip higher types
            Room available = findAvailableRoom(t, startDay, duration);
            if (available != null) return available; // Return if found
        }
        return null; // No suitable room
    }
}
