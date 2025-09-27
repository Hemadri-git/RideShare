package com.example.rideshare;

/**
 * Encapsulation: Rider fields are private with getters.
 */
public class Rider {
    private String name;
    private String pickupLocation;
    private String dropLocation;

    public Rider(String name, String pickupLocation, String dropLocation) {
        this.name = name;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
    }

    public String getName() {
        return name;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }
}
