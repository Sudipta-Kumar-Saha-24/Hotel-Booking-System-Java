package hotel.utils;

import java.io.*;

import hotel.menu.Hotel;

/**
 * Author: Sudipta Kumar Saha
 * Assignment: ITECH2306 – Assignment 2
 * Purpose: Utility class for saving and loading Hotel data using serialization
 * This class provides static methods to save a Hotel object to a file and load it back.
 */
public class FileIOHelper {

    /**
     * Saves the Hotel object to a file using Java serialization.
     * The file is saved under the 'src' directory.
     *
     * @param hotel    the Hotel object to save
     * @param filename the name of the file to save to
     */
    public static void saveHotel(Hotel hotel, String filename) {
        try {
            // Get absolute path to the src folder
            String srcPath = new File("src").getAbsolutePath();
            File file = new File(srcPath, filename);

            // Create ObjectOutputStream to write the object
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file));
            out.writeObject(hotel);
            out.close();

            System.out.println("✅ Hotel data saved to: " + file.getAbsolutePath());
        } catch (IOException e) {
            // Handle I/O errors
            System.out.println("❌ Error saving hotel data: " + e.getMessage());
        }
    }

    /**
     * Loads a Hotel object from a file using Java deserialization.
     * If loading fails, a new Hotel object is returned.
     *
     * @param filename the name of the file to load from
     * @return the deserialized Hotel object or a new instance if loading fails
     */
    public static Hotel loadHotel(String filename) {
        try {
            // Get absolute path to the src folder
            String srcPath = new File("src").getAbsolutePath();
            File file = new File(srcPath, filename);

            // Create ObjectInputStream to read the object
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));
            Hotel hotel = (Hotel) in.readObject();
            in.close();

            System.out.println("✅ Hotel data loaded from: " + file.getAbsolutePath());
            return hotel;
        } catch (IOException | ClassNotFoundException e) {
            // Handle loading failure and return a new Hotel object
            System.out.println("❌ Error loading hotel data: " + e.getMessage());
            return new Hotel();
        }
    }
}
