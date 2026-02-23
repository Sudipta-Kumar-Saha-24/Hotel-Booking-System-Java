package hotel.guests; // Package for guest-related classes

// BusinessGuest represents a guest affiliated with a business
public class BusinessGuest extends Guest {
    private static final long serialVersionUID = 1L; // For serialization compatibility

    private String phone; // Phone number of the guest
    private int rewardsNumber; // Rewards program number (0 if not enrolled)
    private Business business; // Reference to the associated business

    // Constructor to initialize a business guest
    public BusinessGuest(String name, String phone, int rewardsNumber, Business business) {
        super(name); // Call the constructor of the superclass (Guest)
        this.phone = phone;
        this.rewardsNumber = rewardsNumber;
        this.business = business;
    }

    // Get the guest's phone number
    public String getPhone() {
        return phone;
    }

    // Get the rewards number
    public int getRewardsNumber() {
        return rewardsNumber;
    }

    // Get the associated business
    public Business getBusiness() {
        return business;
    }

    // Override method to indicate this is a business guest
    @Override
    public boolean isBusinessGuest() {
        return true;
    }
}
