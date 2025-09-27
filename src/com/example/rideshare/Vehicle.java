package com.example.rideshare;

/**
 * Abstraction + Inheritance: Vehicle is abstract and defines contract for calculateFare.
 */
public abstract class Vehicle {
    protected String vehicleNumber;
    protected String driverName;

    public Vehicle(String vehicleNumber, String driverName) {
        this.vehicleNumber = vehicleNumber;
        this.driverName = driverName;
    }

    public void startRide() {
        System.out.println("Ride started by " + driverName + " (" + vehicleNumber + ")");
    }

    // Polymorphism: subclasses implement fare calculation differently
    public abstract double calculateFare(double distance);
}
