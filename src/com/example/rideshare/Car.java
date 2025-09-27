package com.example.rideshare;

public class Car extends Vehicle {
    private static final double RATE_PER_KM = 15.0;

    public Car(String vehicleNumber, String driverName) {
        super(vehicleNumber, driverName);
    }

    @Override
    public double calculateFare(double distance) {
        return distance * RATE_PER_KM;
    }
}
