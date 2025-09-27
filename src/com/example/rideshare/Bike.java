package com.example.rideshare;

public class Bike extends Vehicle {
    private static final double RATE_PER_KM = 8.0;

    public Bike(String vehicleNumber, String driverName) {
        super(vehicleNumber, driverName);
    }

    @Override
    public double calculateFare(double distance) {
        return distance * RATE_PER_KM;
    }
}
