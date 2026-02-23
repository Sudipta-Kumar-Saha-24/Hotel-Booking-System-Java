package hotel.guests; // Package for guest-related classes

import java.io.Serializable; // For saving/loading objects
import java.util.ArrayList; // For managing list of employees

// Business class represents a company that sends business guests to the hotel
public class Business implements Serializable {
    private static final long serialVersionUID = 1L; // For serialization compatibility

    private String name; // Name of the business
    private String contactPerson; // Contact person for the business
    private ArrayList<BusinessGuest> employees; // List of employees from this business

    // Constructor to initialize business name and contact person
    public Business(String name, String contactPerson) {
        this.name = name;
        this.contactPerson = contactPerson;
        this.employees = new ArrayList<>(); // Initialize empty employee list
    }

    // Get the name of the business
    public String getName() {
        return name;
    }

    // Get the contact person's name
    public String getContactPerson() {
        return contactPerson;
    }

    // Add a business guest (employee) to the list
    public void addEmployee(BusinessGuest guest) {
        employees.add(guest);
    }

    // Get the list of employees
    public ArrayList<BusinessGuest> getEmployees() {
        return employees;
    }
}
