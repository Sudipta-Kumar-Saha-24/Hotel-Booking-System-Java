package hotel.guests;

public class GeneralGuest extends Guest {
    private static final long serialVersionUID = 1L;

    private String address;
    private String phone;
    private String id; // license or passport

    public GeneralGuest(String name, String address, String phone, String id) {
        super(name);
        this.address = address;
        this.phone = phone;
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getId() {
        return id;
    }

    @Override
    public boolean isBusinessGuest() {
        return false;
    }
}
