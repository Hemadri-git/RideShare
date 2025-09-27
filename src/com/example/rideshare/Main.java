package com.example.rideshare;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("=== RideShare (Simple) ===");

            System.out.print("Enter rider name: ");
            String name = sc.nextLine().trim();

            System.out.print("Enter pickup location: ");
            String pickup = sc.nextLine().trim();

            System.out.print("Enter drop location: ");
            String drop = sc.nextLine().trim();

            int vehicleChoice = 0;
            while (vehicleChoice != 1 && vehicleChoice != 2) {
                System.out.print("Choose vehicle (1 = Car, 2 = Bike): ");
                String line = sc.nextLine().trim();
                try {
                    vehicleChoice = Integer.parseInt(line);
                    if (vehicleChoice != 1 && vehicleChoice != 2) {
                        System.out.println("Please enter 1 or 2.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Enter 1 or 2.");
                }
            }

            double distance = -1;
            while (distance < 0) {
                System.out.print("Enter distance in km (e.g., 12.5): ");
                String dline = sc.nextLine().trim();
                try {
                    distance = Double.parseDouble(dline);
                    if (distance < 0) {
                        System.out.println("Distance cannot be negative.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number. Try again.");
                }
            }

            System.out.print("Enter driver name: ");
            String driverName = sc.nextLine().trim();
            System.out.print("Enter vehicle number: ");
            String vehicleNumber = sc.nextLine().trim();

            Rider rider = new Rider(name, pickup, drop);
            Vehicle vehicle = (vehicleChoice == 1)
                    ? new Car(vehicleNumber, driverName)
                    : new Bike(vehicleNumber, driverName);

            RideBooking manager = new RideManager();
            manager.bookRide(rider, vehicle, distance);

        } finally {
            sc.close();
        }
    }
}
