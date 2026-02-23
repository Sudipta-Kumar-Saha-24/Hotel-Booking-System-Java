package hotel.tests;

import hotel.guests.GeneralGuest;
import hotel.menu.*;
import hotel.utils.Offer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Author: Sudipta Kumar Saha
 * Assignment: ITECH2306 – Assignment 2
 * Purpose: Unit tests for the Booking class
 * This test class checks correct total cost, deposit handling, and booking ID assignment
 * for different guest bookings using JUnit 5 test cases.
 */


public class BookingTest {

    // Test case to verify the booking cost calculation for a GeneralGuest without any offer
    @Test
    public void testGeneralGuestBookingCostWithoutOffers() {
        // Creating a basic room
        Room room = new Room(1, RoomType.BASIC);
        
        // Creating a general guest
        GeneralGuest guest = new GeneralGuest("Alex", "123 St", "000", "ID123");
        
        // Creating an offer with no discounts or perks
        Offer offer = new Offer(false, false);

        // Creating a booking instance with total cost 260 and deposit paid 130
        Booking booking = new Booking(guest, room, 1, 2, true, offer, 260, 130);

        // Asserting the total cost, deposit paid, and outstanding amount
        assertEquals(260, booking.getTotalCost());          // Expected total cost
        assertEquals(130, booking.getDepositPaid());        // Expected deposit paid
        assertEquals(130, booking.getOutstandingAmount());  // Expected outstanding amount
    }

    // Test case to ensure booking ID increments correctly between bookings
    @Test
    public void testBookingIDIncrements() {
        // Creating a deluxe room
        Room room = new Room(2, RoomType.DELUXE);
        
        // Creating a general guest
        GeneralGuest guest = new GeneralGuest("Sam", "XYZ", "999", "LIC99");

        // Creating two booking instances for the same guest and room
        Booking b1 = new Booking(guest, room, 5, 1, false, null, 141, 100);
        Booking b2 = new Booking(guest, room, 10, 1, false, null, 141, 100);

        // Verifying that the second booking ID is exactly one greater than the first
        assertEquals(b1.getBookingId() + 1, b2.getBookingId());
    }
}
