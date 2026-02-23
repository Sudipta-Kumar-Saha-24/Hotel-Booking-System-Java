package hotel.menu; // Package declaration

import java.io.Serializable; // For object serialization

import hotel.guests.Guest;
import hotel.utils.Offer;

// Booking class to represent a hotel booking; implements Serializable for file saving/loading
public class Booking implements Serializable {
    private static final long serialVersionUID = 1L; // Version ID for serialization compatibility

    private static int nextBookingId = 100; // Static counter for generating unique booking IDs

    private int bookingId; // Unique booking ID
    private Guest guest; // Guest associated with the booking
    private Room room; // Room booked
    private int startDay; // Start day of the booking
    private int duration; // Duration in nights
    private boolean includesBreakfast; // Whether breakfast is included
    private Offer offer; // Any offer/discount applied
    private double totalCost; // Total cost of the booking
    private double depositPaid; // Amount of deposit paid

    // Constructor to initialize a booking
    public Booking(Guest guest, Room room, int startDay, int duration, boolean includesBreakfast, Offer offer, double totalCost, double depositPaid) {
        this.bookingId = nextBookingId++; // Assign unique ID and increment counter
        this.guest = guest;
        this.room = room;
        this.startDay = startDay;
        this.duration = duration;
        this.includesBreakfast = includesBreakfast;
        this.offer = offer;
        this.totalCost = totalCost;
        this.depositPaid = depositPaid;
    }

    // Getter for booking ID
    public int getBookingId() {
        return bookingId;
    }

    // Getter for guest
    public Guest getGuest() {
        return guest;
    }

    // Getter for room
    public Room getRoom() {
        return room;
    }

    // Getter for start day
    public int getStartDay() {
        return startDay;
    }

    // Getter for duration
    public int getDuration() {
        return duration;
    }

    // Check if breakfast is included
    public boolean isIncludesBreakfast() {
        return includesBreakfast;
    }

    // Getter for offer
    public Offer getOffer() {
        return offer;
    }

    // Getter for total cost
    public double getTotalCost() {
        return totalCost;
    }

    // Getter for deposit paid
    public double getDepositPaid() {
        return depositPaid;
    }

    // Calculate outstanding amount to be paid
    public double getOutstandingAmount() {
        return totalCost - depositPaid;
    }

    // Check if the booking is for a business guest
    public boolean isBusinessBooking() {
        return guest.isBusinessGuest();
    }
}
