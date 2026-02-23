package hotel.guests;

import java.io.Serializable;

public abstract class Guest implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String name;

    public Guest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract boolean isBusinessGuest();
}
