package hotel.tests;

import org.junit.jupiter.api.Test;

import hotel.menu.Room;
import hotel.menu.RoomType;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Author: Sudipta Kumar Saha
 * Assignment: ITECH2306 – Assignment 2
 * Purpose: Unit tests for the Room class
 * This test class is used to validate room availability, booking, and cancellation functionality
 * using JUnit 5 test cases.
 */


public class RoomTest {

    // Test to verify room availability before and after booking
    @Test
    public void testRoomAvailability() {
        // Creating a DELUXE room with room number 1
        Room room = new Room(1, RoomType.DELUXE);

        // Initially, the room should be available for day 5 for 3 nights
        assertTrue(room.isAvailable(5, 3));

        // Book the room starting day 5 for 3 nights with booking ID 101
        room.book(5, 3, 101);

        // After booking, it should no longer be available for the same period
        assertFalse(room.isAvailable(5, 3));

        // The room should also not be available starting day 6 (overlaps with booking)
        assertFalse(room.isAvailable(6, 1));

        // Room should be available starting from day 10 onwards
        assertTrue(room.isAvailable(10, 2));
    }

    // Test to verify cancelling a booking and restoring room availability
    @Test
    public void testCancelBooking() {
        // Creating an EXECUTIVE room with room number 2
        Room room = new Room(2, RoomType.EXECUTIVE);

        // Book the room for day 10 for 2 nights with booking ID 200
        room.book(10, 2, 200);

        // After booking, the room should not be available for that period
        assertFalse(room.isAvailable(10, 2));

        // Cancel the booking
        room.cancel(10, 2);

        // After cancellation, the room should be available again
        assertTrue(room.isAvailable(10, 2));
    }
}
