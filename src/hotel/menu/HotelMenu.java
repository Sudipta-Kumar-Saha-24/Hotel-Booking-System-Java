package hotel.menu; // Package declaration

import hotel.guests.*;
import hotel.gui.BookingGUI;
import hotel.utils.FileIOHelper;
import hotel.utils.Offer;
import hotel.utils.TravelAgencyProcessor;

import java.util.Scanner; // Importing Scanner class for user input

public class HotelMenu { // Main menu class for the hotel booking system
 
    public static void main(String[] args) { // Entry point of the application
        Scanner scanner = new Scanner(System.in); // Scanner to read input from user
        Hotel hotel = new Hotel(); // Creating a new Hotel object

        while (true) { // Infinite loop to continuously show the menu
            System.out.println("\n===== HOTEL BOOKING MENU ====="); // Displaying the menu
            System.out.println("1. Create booking for general guest");
            System.out.println("2. Create booking for business guest");
            System.out.println("3. Add new business");
            System.out.println("4. Add employee to business");
            System.out.println("5. Show booking summary for a day");
            System.out.println("6. Show booking details by ID");
            System.out.println("7. Cancel a booking");
            System.out.println("8. Show business booking summary");
            System.out.println("9. Open booking GUI (general guests)");
            System.out.println("10. Save data");
            System.out.println("11. Load data");
            System.out.println("12. Process travel agency bookings");
            System.out.println("13. Quit");
            System.out.print("Select an option: "); // Asking user to select an option

            int choice = Integer.parseInt(scanner.nextLine()); // Reading user choice

            switch (choice) { // Switch-case to handle each menu option
            case 1 -> { // Option 1: Booking for general guest
                System.out.println("--- General Guest Booking (Manual) ---");
                System.out.print("Name: ");
                String name = scanner.nextLine(); // Reading guest name
                System.out.print("Address: ");
                String address = scanner.nextLine(); // Reading address
                System.out.print("Phone: ");
                String phone = scanner.nextLine(); // Reading phone number
                System.out.print("ID (passport/license): ");
                String id = scanner.nextLine(); // Reading ID

                System.out.print("Room Type (BASIC / DELUXE / EXECUTIVE): ");
                RoomType type = RoomType.valueOf(scanner.nextLine().trim().toUpperCase()); // Reading room type

                System.out.print("Start Day (1–30): ");
                int startDay = Integer.parseInt(scanner.nextLine()); // Start day
                System.out.print("Duration (nights): ");
                int nights = Integer.parseInt(scanner.nextLine()); // Duration of stay

                System.out.print("Include breakfast? (y/n): ");
                boolean breakfast = scanner.nextLine().trim().equalsIgnoreCase("y"); // Breakfast inclusion

                System.out.print("Use Midweek Discount? (y/n): ");
                boolean midweek = scanner.nextLine().trim().equalsIgnoreCase("y"); // Midweek discount

                System.out.print("Use Weekend Breakfast Offer? (y/n): ");
                boolean weekend = scanner.nextLine().trim().equalsIgnoreCase("y"); // Weekend breakfast offer

                Room room = hotel.findAvailableRoom(type, startDay, nights); // Checking room availability
                if (room == null) {
                    System.out.println("No room available for that type and dates.");
                    break; // Exit if no room is available
                }

                Offer offer = new Offer(midweek, weekend); // Creating offer object

                // Calculate base cost of booking
                double base = 0;
                for (int i = 0; i < nights; i++) {
                    int morning = startDay + i + 1;
                    switch (type) {
                        case BASIC -> base += (morning == 6 || morning == 7) ? 125 : 105;
                        case DELUXE -> base += (morning == 6 || morning == 7) ? 170 : 141;
                        case EXECUTIVE -> base += 220;
                    }
                }

                base = offer.applyRoomDiscount(type, base, startDay, nights); // Apply discount
                if (breakfast) base += offer.getBreakfastCost(type == RoomType.DELUXE, nights); // Add breakfast cost if applicable

                System.out.println("Total Cost: $" + String.format("%.2f", base)); // Show total cost
                System.out.print("Enter deposit (at least 50%): ");
                double deposit = Double.parseDouble(scanner.nextLine()); // Reading deposit

                if (deposit < base * 0.5 || deposit > base) { // Validate deposit
                    System.out.println("Invalid deposit amount. Must be 50–100%.");
                    break;
                }

                GeneralGuest guest = new GeneralGuest(name, address, phone, id); // Create guest object
                Booking booking = new Booking(guest, room, startDay, nights, breakfast, offer, base, deposit); // Create booking
                hotel.addGuest(guest); // Add guest to hotel
                hotel.addBooking(booking); // Add booking to hotel

                System.out.println("Booking Confirmed! Booking ID: " + booking.getBookingId()); // Confirm booking
            }
            case 2 -> { // Option 2: Booking for business guest
                if (hotel.getBusinesses().isEmpty()) {
                    System.out.println("⚠️ No businesses found. Please add a business first (Option 3).");
                    break; // No business available
                }

                System.out.println("Select a business:");
                for (int i = 0; i < hotel.getBusinesses().size(); i++) {
                    System.out.println((i + 1) + ". " + hotel.getBusinesses().get(i).getName());
                }
                int bizChoice = Integer.parseInt(scanner.nextLine()) - 1; // Business selection
                Business selectedBiz = hotel.getBusinesses().get(bizChoice);

                System.out.print("Employee name: ");
                String name = scanner.nextLine(); // Read employee name
                System.out.print("Phone number: ");
                String phone = scanner.nextLine(); // Read phone number
                System.out.print("Rewards number (0 if none): ");
                int rewards = Integer.parseInt(scanner.nextLine()); // Read rewards number

                BusinessGuest guest = new BusinessGuest(name, phone, rewards, selectedBiz); // Create business guest
                selectedBiz.addEmployee(guest); // Add to business
                hotel.addGuest(guest); // Add to hotel

                System.out.print("Room type (BASIC / DELUXE / EXECUTIVE): ");
                RoomType type = RoomType.valueOf(scanner.nextLine().toUpperCase()); // Read room type
                System.out.print("Start day: ");
                int startDay = Integer.parseInt(scanner.nextLine()); // Read start day
                System.out.print("Nights: ");
                int nights = Integer.parseInt(scanner.nextLine()); // Read duration

                Room room = hotel.findAvailableRoom(type, startDay, nights); // Check availability
                if (room == null) {
                    System.out.println("❌ No available room for those dates.");
                    break;
                }

                double cost = 0;
                for (int i = 0; i < nights; i++) { // Calculate cost
                    int morning = startDay + i + 1;
                    switch (type) {
                        case BASIC -> cost += (morning == 6 || morning == 7) ? 125 : 105;
                        case DELUXE -> cost += (morning == 6 || morning == 7) ? 170 : 141;
                        case EXECUTIVE -> cost += 220;
                    }
                }

                double deposit = 0; // Business guests don't pay upfront
                Booking booking = new Booking(guest, room, startDay, nights, false, null, cost, deposit); // Create booking
                hotel.addBooking(booking); // Add booking

                System.out.println("✅ Booking created for business guest. Booking ID: " + booking.getBookingId());
            }

            case 3 -> { // Option 3: Add a new business
                System.out.print("Business name: ");
                String name = scanner.nextLine(); // Read business name
                System.out.print("Contact person: ");
                String contact = scanner.nextLine(); // Read contact
                hotel.getBusinesses().add(new Business(name, contact)); // Add business
                System.out.println("Business added.");
            }

            case 4 -> { // Option 4: Add employee to business
                if (hotel.getBusinesses().isEmpty()) {
                    System.out.println("⚠️ No businesses found. Please add a business first (Option 3).");
                    break;
                }

                System.out.println("Select business to add employee:");
                int index = 1;
                for (Business b : hotel.getBusinesses()) {
                    System.out.println(index++ + ". " + b.getName());
                }

                int selected = Integer.parseInt(scanner.nextLine()) - 1;
                Business selectedBusiness = hotel.getBusinesses().get(selected); // Get selected business

                System.out.print("Employee name: ");
                String name = scanner.nextLine(); // Read name
                System.out.print("Phone: ");
                String phone = scanner.nextLine(); // Read phone
                System.out.print("Rewards number (0 if none): ");
                int rewards = Integer.parseInt(scanner.nextLine()); // Read rewards number

                BusinessGuest guest = new BusinessGuest(name, phone, rewards, selectedBusiness); // Create guest
                selectedBusiness.addEmployee(guest); // Add to business
                hotel.addGuest(guest); // Add to hotel
                System.out.println("✅ Employee added to business.");
            }

            case 5 -> { // Option 5: Show booking summary for a specific day
                System.out.print("Enter day (1–30): ");
                int day = Integer.parseInt(scanner.nextLine());
                for (Room room : hotel.getRooms()) {
                    String status = room.isBookedOn(day) ?
                        "Booked (Booking ID: " + room.getBookingIdForDay(day) + ")" :
                        "Available";
                    System.out.println("Room " + room.getRoomNumber() + " (" + room.getRoomType() + "): " + status);
                }
            }

            case 6 -> { // Option 6: Show booking details by booking ID
                System.out.print("Booking ID: ");
                int id = Integer.parseInt(scanner.nextLine());
                Booking booking = hotel.findBookingById(id);
                if (booking == null) {
                    System.out.println("Booking not found.");
                } else {
                    System.out.println("Guest: " + booking.getGuest().getName());
                    System.out.println("Room: " + booking.getRoom().getRoomType());
                    System.out.println("From day " + booking.getStartDay() + " for " + booking.getDuration() + " nights");
                    System.out.println("Includes breakfast: " + booking.isIncludesBreakfast());
                    if (booking.getOffer() != null) {
                        System.out.println("Offer Applied: " +
                            (booking.getOffer().isMidweekDiscount() ? "Midweek 20% " : "") +
                            (booking.getOffer().isWeekendBreakfastDiscount() ? "Weekend Breakfast $2" : ""));
                    }
                    System.out.println("Total Cost: $" + booking.getTotalCost());
                    System.out.println("Deposit Paid: $" + booking.getDepositPaid());
                    System.out.println("Remaining: $" + booking.getOutstandingAmount());

                    if (!booking.isBusinessBooking()) { // General guest
                        GeneralGuest g = (GeneralGuest) booking.getGuest();
                        System.out.println("Address: " + g.getAddress());
                        System.out.println("Phone: " + g.getPhone());
                        System.out.println("ID: " + g.getId());
                    } else { // Business guest
                        BusinessGuest b = (BusinessGuest) booking.getGuest();
                        System.out.println("Business: " + b.getBusiness().getName());
                        System.out.println("Phone: " + b.getPhone());
                        System.out.println("Rewards #: " + b.getRewardsNumber());
                    }
                }
            }

            case 7 -> { // Option 7: Cancel a booking
                System.out.print("Booking ID to cancel: ");
                int id = Integer.parseInt(scanner.nextLine());
                Booking b = hotel.findBookingById(id);
                if (b == null) {
                    System.out.println("Booking not found.");
                } else {
                    double refund = 0;
                    if (!b.isBusinessBooking()) {
                        double fee = b.getTotalCost() * 0.35; // 35% cancellation fee
                        refund = b.getDepositPaid() - fee;
                        System.out.println("General guest. Refund = $" + String.format("%.2f", refund));
                    } else {
                        System.out.println("Business guest. $50 cancellation fee retained.");
                    }
                    hotel.cancelBooking(id); // Cancel booking
                    System.out.println("Booking cancelled.");
                }
            }

            case 8 -> { // Option 8: Show booking summary for a business
                if (hotel.getBusinesses().isEmpty()) {
                    System.out.println("⚠️ No businesses found. Please add a business first (Option 3).");
                    break;
                }

                System.out.println("Choose a business:");
                int i = 1;
                for (Business b : hotel.getBusinesses()) {
                    System.out.println(i++ + ". " + b.getName());
                }

                int sel = Integer.parseInt(scanner.nextLine()) - 1;
                Business business = hotel.getBusinesses().get(sel);
                double totalDue = 0;

                for (Booking b : hotel.getBookings()) {
                    if (b.isBusinessBooking()) {
                        BusinessGuest guest = (BusinessGuest) b.getGuest();
                        if (guest.getBusiness().equals(business)) {
                            System.out.println(guest.getName() + " | Days: " + b.getStartDay() +
                                "-" + (b.getStartDay() + b.getDuration() - 1) +
                                " | " + b.getRoom().getRoomType() +
                                " | Paid: $" + b.getDepositPaid() +
                                " | Due: $" + b.getOutstandingAmount());
                            totalDue += b.getOutstandingAmount(); // Sum due
                        }
                    }
                }

                System.out.println("Total due from business: $" + totalDue);
            }

            case 9 -> { // Option 9: Open GUI booking window
                new BookingGUI(hotel);
            }

            case 10 -> { // Option 10: Save hotel data to file
                FileIOHelper.saveHotel(hotel, "hoteldata.dat");
            }

            case 11 -> { // Option 11: Load hotel data from file
                hotel = FileIOHelper.loadHotel("hoteldata.dat");
            }

            case 12 -> { // Option 12: Process travel agency bookings
                System.out.print("Enter input file: ");
                String input = scanner.nextLine();
                System.out.print("Enter output file: ");
                String output = scanner.nextLine();
                TravelAgencyProcessor.processFile(hotel, input, output); // Process file
            }

            case 13 -> { // Option 13: Exit the program
                System.out.println("Thank you. Goodbye!");
                System.exit(0); // Exit
            }

            default -> System.out.println("Invalid option."); // Invalid menu input
            }
        }
    }
}
