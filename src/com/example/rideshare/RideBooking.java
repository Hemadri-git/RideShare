package com.example.rideshare;

/**
 * Abstraction: interface defines booking contract
 */
public interface RideBooking {
    void bookRide(Rider rider, Vehicle vehicle, double distance);
}
