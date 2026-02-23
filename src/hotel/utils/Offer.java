package hotel.utils;

import java.io.Serializable;

import hotel.menu.RoomType;

/**
 * Author: Sudipta Kumar Saha
 * Assignment: ITECH2306 – Assignment 2
 * Purpose: Represents promotional offers for room bookings
 * This class handles midweek discounts and breakfast cost calculations
 * based on room type, day of booking, and duration.
 */
public class Offer implements Serializable {
    private static final long serialVersionUID = 1L;

    // Flags indicating which offers are active
    private boolean midweekDiscount;
    private boolean weekendBreakfastDiscount;

    // Constructor to initialize the offer options
    public Offer(boolean midweekDiscount, boolean weekendBreakfastDiscount) {
        this.midweekDiscount = midweekDiscount;
        this.weekendBreakfastDiscount = weekendBreakfastDiscount;
    }

    // Returns whether a midweek discount is enabled
    public boolean isMidweekDiscount() {
        return midweekDiscount;
    }

    // Returns whether a weekend breakfast discount is enabled
    public boolean isWeekendBreakfastDiscount() {
        return weekendBreakfastDiscount;
    }

    /**
     * Applies a 20% discount on the base room cost if:
     * - Midweek discount is enabled
     * - Room type is BASIC or DELUXE
     * - Booking is exactly for 3 nights
     * - None of the booked days fall on a weekend (Saturday=6, Sunday=7)
     *
     * @param roomType the type of room booked
     * @param baseCost the original cost before discount
     * @param startDay the starting day of booking (1=Monday, 7=Sunday)
     * @param duration number of nights booked
     * @return discounted cost or original base cost
     */
    public double applyRoomDiscount(RoomType roomType, double baseCost, int startDay, int duration) {
        if (midweekDiscount && (roomType == RoomType.BASIC || roomType == RoomType.DELUXE)) {
            boolean noWeekend = true;
            for (int i = 0; i < duration; i++) {
                int morning = startDay + i + 1;
                if (morning == 6 || morning == 7) { // Saturday or Sunday
                    noWeekend = false;
                    break;
                }
            }
            if (noWeekend && duration == 3) {
                return baseCost * 0.8; // Apply 20% discount
            }
        }
        return baseCost;
    }

    /**
     * Calculates the cost of breakfast based on room type and discount
     * - Deluxe guests with breakfast discount pay $2 per day
     * - Others pay $25 per day
     *
     * @param isDeluxe whether the room is deluxe
     * @param duration number of days breakfast is needed
     * @return total breakfast cost
     */
    public double getBreakfastCost(boolean isDeluxe, int duration) {
        if (isDeluxe && weekendBreakfastDiscount) {
            return duration * 2;
        }
        return duration * 25;
    }
}
