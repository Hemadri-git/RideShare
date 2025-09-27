package com.example.rideshare;

public class RideManager implements RideBooking {
    @Override
    public void bookRide(Rider rider, Vehicle vehicle, double distance) {
        vehicle.startRide();
        double fare = vehicle.calculateFare(distance);
        System.out.println("Rider: " + rider.getName());
        System.out.println("Pickup: " + rider.getPickupLocation());
        System.out.println("Drop: " + rider.getDropLocation());
        System.out.printf("Distance: %.2f km%n", distance);
        System.out.printf("Fare: ₹%.2f%n", fare);
    }
}
