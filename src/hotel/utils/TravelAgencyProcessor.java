package hotel.utils;

import hotel.guests.*;
import hotel.menu.*;

import java.io.*;
import java.util.Scanner;

/**
 * Author: Sudipta Kumar Saha
 * Assignment: ITECH2306 – Assignment 2
 * Purpose: Processes bulk bookings from a travel agency text file
 * This utility reads guest booking requests from an input file, allocates rooms if possible,
 * and writes the booking results (success or failure) to an output file.
 */
public class TravelAgencyProcessor {

    /**
     * Processes a travel agency input file, creates bookings, and writes results to an output file.
     *
     * @param hotel          the Hotel object managing rooms and bookings
     * @param inputFileName  name of the input file (in src/) containing booking requests
     * @param outputFileName name of the output file (in src/) to write booking results
     */
    public static void processFile(Hotel hotel, String inputFileName, String outputFileName) {
        try {
            // Always look in src/ folder for input and output files
            File inputFile = new File("src" + File.separator + inputFileName);
            File outputFile = new File("src" + File.separator + outputFileName);

            Scanner in = new Scanner(inputFile);
            PrintWriter out = new PrintWriter(outputFile);

            // Read the number of booking records
            int records = Integer.parseInt(in.nextLine().trim());

            // Loop through each booking request
            for (int i = 0; i < records; i++) {
                // Read guest name and booking details
                String name = in.nextLine().trim();
                int startDay = Integer.parseInt(in.nextLine().trim());
                int nights = Integer.parseInt(in.nextLine().trim());
                RoomType type = RoomType.valueOf(in.nextLine().trim().toUpperCase());
                double deposit = Double.parseDouble(in.nextLine().trim());

                // Try to find a room of requested type, or a fallback room if none available
                Room room = hotel.findAvailableRoom(type, startDay, nights);
                if (room == null) room = hotel.findFallbackRoom(type, startDay, nights);

                if (room != null) {
                    // Calculate cost based on room type and whether it's weekend or weekday
                    double cost = 0;
                    for (int d = 0; d < nights; d++) {
                        int morning = startDay + d + 1;
                        switch (room.getRoomType()) {
                            case BASIC -> cost += (morning == 6 || morning == 7) ? 125 : 105;
                            case DELUXE -> cost += (morning == 6 || morning == 7) ? 170 : 141;
                            case EXECUTIVE -> cost += 220;
                        }
                    }

                    // Check if deposit meets the minimum 50%
                    double minDeposit = cost * 0.5;
                    if (deposit >= minDeposit) {
                        // Create guest and booking if deposit is sufficient
                        GeneralGuest guest = new GeneralGuest(name, "N/A", "N/A", "N/A");
                        Booking booking = new Booking(guest, room, startDay, nights, false, null, cost, deposit);
                        hotel.addGuest(guest);
                        hotel.addBooking(booking);

                        // Write booking success to output file
                        out.println("BOOKED: " + name + " | Wanted: " + type +
                                " | Given: " + room.getRoomType() + " | Paid: $" + deposit +
                                " | Owed: $" + (cost - deposit));
                    } else {
                        // Write booking failure due to insufficient deposit
                        out.println("FAILED: " + name + " | " + type +
                                " | Insufficient deposit (Required: $" + minDeposit + ")");
                    }
                } else {
                    // Write booking failure due to no available rooms
                    out.println("FAILED: " + name + " | " + type + " | No available rooms");
                }
            }

            // Close input and output streams
            in.close();
            out.close();
            System.out.println("✅ Travel agency bookings processed and saved to: " + outputFile.getAbsolutePath());
        } catch (Exception e) {
            // Catch all exceptions and report error
            System.out.println("❌ Error processing travel agency file: " + e.getMessage());
        }
    }
}
