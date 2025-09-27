import java.util.Scanner;

public class RideShareQuick {
    // Rider (encapsulation)
    static class Rider {
        private String name, pickup, drop;
        Rider(String name, String pickup, String drop) {
            this.name = name; this.pickup = pickup; this.drop = drop;
        }
        public String getName() { return name; }
        public String getPickupLocation() { return pickup; }
        public String getDropLocation() { return drop; }
    }

    // Vehicle (abstraction + inheritance)
    static abstract class Vehicle {
        protected String vehicleNumber, driverName;
        Vehicle(String vehicleNumber, String driverName) {
            this.vehicleNumber = vehicleNumber; this.driverName = driverName;
        }
        public void startRide() {
            System.out.println("Ride started by " + driverName + " (" + vehicleNumber + ")");
        }
        public abstract double calculateFare(double distance);
    }

    static class Car extends Vehicle {
        static final double RATE = 15.0;
        Car(String vnum, String driver) { super(vnum, driver); }
        public double calculateFare(double distance) { return distance * RATE; }
    }

    static class Bike extends Vehicle {
        static final double RATE = 8.0;
        Bike(String vnum, String driver) { super(vnum, driver); }
        public double calculateFare(double distance) { return distance * RATE; }
    }

    // RideBooking (interface)
    interface RideBooking {
        void bookRide(Rider rider, Vehicle vehicle, double distance);
    }

    static class RideManager implements RideBooking {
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Rider name: ");
            String name = sc.nextLine();
            System.out.print("Pickup: ");
            String pickup = sc.nextLine();
            System.out.print("Drop: ");
            String drop = sc.nextLine();
            System.out.print("Vehicle (1=Car,2=Bike): ");
            int c = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Distance (km): ");
            double d = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Driver name: ");
            String driver = sc.nextLine();
            System.out.print("Vehicle number: ");
            String vnum = sc.nextLine();

            Rider rider = new Rider(name, pickup, drop);
            Vehicle v = (c == 1) ? new Car(vnum, driver) : new Bike(vnum, driver);
            new RideManager().bookRide(rider, v, d);
        } finally {
            sc.close();
        }
    }
}
