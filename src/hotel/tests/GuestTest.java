package hotel.tests;

import org.junit.jupiter.api.Test;

import hotel.guests.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Author: Sudipta Kumar Saha
 * Assignment: ITECH2306 – Assignment 2
 * Purpose: Unit tests for the Guest hierarchy (GeneralGuest and BusinessGuest)
 * This test class verifies polymorphism and business guest details such as contact and rewards
 * using JUnit 5 test cases.
 */


public class GuestTest {

    // Test to verify polymorphic behavior between GeneralGuest and BusinessGuest
    @Test
    public void testPolymorphismWithGuests() {
        // Creating a GeneralGuest instance assigned to a Guest reference
        Guest g1 = new GeneralGuest("Tom", "Addr", "555", "PASS");
        
        // Creating a BusinessGuest instance assigned to a Guest reference
        Guest g2 = new BusinessGuest("Emma", "777", 42, new Business("MyCorp", "CEO"));

        // Verifying the isBusinessGuest() behavior using polymorphism
        assertFalse(g1.isBusinessGuest());  // GeneralGuest should return false
        assertTrue(g2.isBusinessGuest());   // BusinessGuest should return true
    }

    // Test to validate the internal data of a BusinessGuest
    @Test
    public void testBusinessGuestDetails() {
        // Creating a Business object
        Business myBiz = new Business("InnovateX", "Alice");
        
        // Creating a BusinessGuest associated with the business
        BusinessGuest guest = new BusinessGuest("Bob", "999", 0, myBiz);

        // Asserting that the guest is correctly associated with the business and has accurate details
        assertEquals("InnovateX", guest.getBusiness().getName());  // Check business name
        assertEquals("999", guest.getPhone());                     // Check phone number
        assertEquals(0, guest.getRewardsNumber());                 // Check rewards number (0 = not enrolled)
    }
}
