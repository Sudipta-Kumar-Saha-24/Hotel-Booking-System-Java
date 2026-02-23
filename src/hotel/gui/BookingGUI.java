package hotel.gui; // Package for GUI components

import hotel.guests.*;
import hotel.menu.*;
import hotel.utils.Offer;

import javax.swing.*; // Swing components for GUI
import java.awt.*; // Layout and graphics
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// BookingGUI class provides a graphical interface for general guest bookings
public class BookingGUI extends JFrame {
    private Hotel hotel; // Reference to the hotel instance

    // Input fields
    private JTextField nameField, addressField, phoneField, idField;
    private JComboBox<String> roomTypeBox;
    private JTextField startDayField, durationField, depositField;
    private JCheckBox breakfastBox, midweekBox, weekendBox;

    private JTextArea quoteArea; // Area to display cost estimates and messages

    private Room selectedRoom; // Room selected after quote generation
    private double totalCost;  // Calculated cost of the booking

    // Constructor to initialize and display the GUI
    public BookingGUI(Hotel hotel) {
        this.hotel = hotel;
        setTitle("General Guest Booking"); // Window title
        setSize(500, 600); // Window size
        setLayout(new GridLayout(0, 2, 5, 5)); // Layout manager
        setLocationRelativeTo(null); // Center window on screen

        // Create and add form fields
        add(new JLabel("Guest Name:")); nameField = new JTextField(); add(nameField);
        add(new JLabel("Address:")); addressField = new JTextField(); add(addressField);
        add(new JLabel("Phone:")); phoneField = new JTextField(); add(phoneField);
        add(new JLabel("Passport/License:")); idField = new JTextField(); add(idField);

        add(new JLabel("Room Type:")); 
        roomTypeBox = new JComboBox<>(new String[]{"BASIC", "DELUXE", "EXECUTIVE"}); // Room types
        add(roomTypeBox);

        add(new JLabel("Start Day (1–30):")); startDayField = new JTextField(); add(startDayField);
        add(new JLabel("Number of Nights:")); durationField = new JTextField(); add(durationField);

        // Special offers checkboxes
        breakfastBox = new JCheckBox("Include Breakfast ($25/night)");
        midweekBox = new JCheckBox("Midweek 20% Off");
        weekendBox = new JCheckBox("Weekend Breakfast $2");

        add(new JLabel("Offers:")); add(breakfastBox);
        add(new JLabel("")); add(midweekBox);
        add(new JLabel("")); add(weekendBox);

        // Buttons for quote and booking
        JButton quoteBtn = new JButton("Get Quote");
        JButton confirmBtn = new JButton("Confirm Booking");

        add(quoteBtn); add(confirmBtn);

        // Field for deposit entry
        add(new JLabel("Enter Deposit:")); depositField = new JTextField(); add(depositField);

        // Display area for cost or status
        quoteArea = new JTextArea(); quoteArea.setEditable(false);
        add(new JLabel("")); add(new JScrollPane(quoteArea)); // Scrollable output

        // Action listener for "Get Quote" button
        quoteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleQuote(); // Estimate booking cost
            }
        });

        // Action listener for "Confirm Booking" button
        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleBooking(); // Finalize booking
            }
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Close only this window
        setVisible(true); // Show the GUI
     // ⬇ Force window to appear on top initially
        setAlwaysOnTop(true);
        toFront();
        requestFocus();
        setAlwaysOnTop(false);
    }

    // Handle "Get Quote" button logic
    private void handleQuote() {
        try {
            int startDay = Integer.parseInt(startDayField.getText().trim());
            int duration = Integer.parseInt(durationField.getText().trim());
            RoomType type = RoomType.valueOf(roomTypeBox.getSelectedItem().toString());

            // Find available room
            selectedRoom = hotel.findAvailableRoom(type, startDay, duration);
            if (selectedRoom == null) {
                quoteArea.setText("No available rooms for selected days.");
                return;
            }

            // Apply offers and calculate cost
            boolean midweek = midweekBox.isSelected();
            boolean weekend = weekendBox.isSelected();
            boolean breakfast = breakfastBox.isSelected();

            Offer offer = new Offer(midweek, weekend);
            double base = 0;
            for (int i = 0; i < duration; i++) {
                int morning = startDay + i + 1;
                switch (type) {
                    case BASIC: base += (morning == 6 || morning == 7) ? 125 : 105; break;
                    case DELUXE: base += (morning == 6 || morning == 7) ? 170 : 141; break;
                    case EXECUTIVE: base += 220; break;
                }
            }

            base = offer.applyRoomDiscount(type, base, startDay, duration);
            if (breakfast) base += offer.getBreakfastCost(type == RoomType.DELUXE, duration);
            totalCost = base;

            // Show estimate and minimum deposit
            quoteArea.setText("Estimated Total: $" + String.format("%.2f", totalCost)
                    + "\nMinimum Deposit: $" + String.format("%.2f", totalCost * 0.5));
        } catch (Exception ex) {
            quoteArea.setText("Please enter valid inputs.");
        }
    }

    // Handle "Confirm Booking" logic
    private void handleBooking() {
        try {
            String depositText = depositField.getText().trim();

            // Check if quote is missing and deposit is empty
            if (selectedRoom == null && depositText.isEmpty()) {
                quoteArea.setText("Please generate quote and enter deposit.");
                return;
            }

            // Check if quote is missing
            if (selectedRoom == null) {
                quoteArea.setText("Please generate quote first.");
                return;
            }

            // Check if deposit field is empty
            if (depositText.isEmpty()) {
                quoteArea.setText("Please enter deposit amount.");
                return;
            }

            double deposit = Double.parseDouble(depositText);

            // Check if deposit is valid
            if (deposit < totalCost * 0.5 || deposit > totalCost) {
                quoteArea.setText("Invalid deposit. Must be 50–100% of total.");
                return;
            }

            // Create guest object
            GeneralGuest guest = new GeneralGuest(
                    nameField.getText().trim(),
                    addressField.getText().trim(),
                    phoneField.getText().trim(),
                    idField.getText().trim()
            );

            // Create offer object based on checkbox selections
            Offer offer = new Offer(midweekBox.isSelected(), weekendBox.isSelected());

            // Create and store booking
            Booking booking = new Booking(
                    guest, selectedRoom,
                    Integer.parseInt(startDayField.getText().trim()),
                    Integer.parseInt(durationField.getText().trim()),
                    breakfastBox.isSelected(),
                    offer, totalCost, deposit
            );

            hotel.addGuest(guest); // Save guest to hotel
            hotel.addBooking(booking); // Save booking to hotel
            quoteArea.setText("Booking Confirmed!\nBooking ID: " + booking.getBookingId());

            clearForm(); // Reset form fields

        } catch (Exception ex) {
            quoteArea.setText("Error creating booking. Check your inputs.");
        }
    }

    // Clear all fields after booking
    private void clearForm() {
        nameField.setText(""); addressField.setText("");
        phoneField.setText(""); idField.setText("");
        startDayField.setText(""); durationField.setText("");
        depositField.setText(""); breakfastBox.setSelected(false);
        midweekBox.setSelected(false); weekendBox.setSelected(false);
    }
}
