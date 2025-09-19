import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

// Abstraction (Interface)
interface RideService {
    void bookRide(String customerName, double distance);
    void cancelRide();
    void completeRide();
    boolean isBooked();
    double getFare();
    String getCustomerName();
}

// Base Class (Encapsulation)
abstract class Vehicle {
    private String vehicleNo;
    private String driverName;

    public Vehicle(String vehicleNo, String driverName) {
        this.vehicleNo = vehicleNo;
        this.driverName = driverName;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public String getDriverName() {
        return driverName;
    }

    // Polymorphism (abstract method)
    public abstract double calculateFare(double distance);
}

// Car Class (Inheritance + Polymorphism)
class Car extends Vehicle {
    private static final double RATE_PER_KM = 15;

    public Car(String vehicleNo, String driverName) {
        super(vehicleNo, driverName);
    }

    @Override
    public double calculateFare(double distance) {
        return RATE_PER_KM * distance;
    }
}

// Bike Class (Inheritance + Polymorphism)
class Bike extends Vehicle {
    private static final double RATE_PER_KM = 8;

    public Bike(String vehicleNo, String driverName) {
        super(vehicleNo, driverName);
    }

    @Override
    public double calculateFare(double distance) {
        return RATE_PER_KM * distance;
    }
}

// Ride class (Encapsulation)
class Ride implements RideService {
    private Vehicle vehicle;
    private String customerName;
    private double distance;
    private boolean isBooked;
    private double fare;

    public Ride(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isBooked = false;
        this.fare = 0.0;
    }

    @Override
    public void bookRide(String customerName, double distance) {
        if (!isBooked) {
            this.customerName = customerName;
            this.distance = distance;
            this.isBooked = true;
            this.fare = vehicle.calculateFare(distance);
            System.out.println("Ride booked successfully!");
            System.out.println("Customer: " + customerName);
            System.out.println("Driver: " + vehicle.getDriverName() + " (" + vehicle.getVehicleNo() + ")");
            System.out.println("Distance: " + distance + " km");
            System.out.println("Estimated Fare: " + String.format("%.2f", fare));
        } else {
            System.out.println("Ride already booked!");
        }
    }

    @Override
    public void cancelRide() {
        if (isBooked) {
            System.out.println("Ride cancelled for " + customerName);
            reset();
        } else {
            System.out.println("No active ride to cancel.");
        }
    }

    @Override
    public void completeRide() {
        if (isBooked) {
            System.out.println("Ride completed for " + customerName);
        } else {
            System.out.println("No active ride to complete.");
        }
    }

    @Override
    public boolean isBooked() {
        return isBooked;
    }

    @Override
    public double getFare() {
        return fare;
    }

    @Override
    public String getCustomerName() {
        return customerName;
    }

    public void markPaid() {
        if (isBooked) {
            System.out.println("Payment of " + String.format("%.2f", fare) + " received. Thank you!");
            reset();
        } else {
            System.out.println("No active ride to pay for.");
        }
    }

    private void reset() {
        this.customerName = null;
        this.distance = 0.0;
        this.isBooked = false;
        this.fare = 0.0;
    }
}

// Main Class
public class RideSharingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Vehicles & rides
        Vehicle car = new Car("KA01AB1234", "Driver A");
        Vehicle bike = new Bike("KA02XY9876", "Driver B");

        List<Ride> rides = new ArrayList<>();
        rides.add(new Ride(car));
        rides.add(new Ride(bike));

        Ride selectedRide;

        while (true) {
            System.out.println("\n--- Ride Sharing Menu ---");
            System.out.println("1. Book a Ride");
            System.out.println("2. Cancel Ride");
            System.out.println("3. Complete Ride");
            System.out.println("4. Pay for Ride");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = readInt(sc);

            if (choice == 5) {
                System.out.println("Thank you for using Ride Sharing App!");
                break;
            }

            System.out.println("Select Vehicle: 1. Car  2. Bike");
            int vChoice = readInt(sc);
            if (vChoice < 1 || vChoice > rides.size()) {
                System.out.println("Invalid vehicle choice.");
                continue;
            }
            selectedRide = rides.get(vChoice - 1);

            switch (choice) {
                case 1 -> { // Book
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter distance (in km): ");
                    double dist = readDouble(sc);
                    selectedRide.bookRide(name, dist);
                }
                case 2 -> selectedRide.cancelRide();
                case 3 -> selectedRide.completeRide();
                case 4 -> {
                    if (!selectedRide.isBooked()) {
                        System.out.println("No active ride to pay for.");
                        break;
                    }

                    // DIRECT PAYMENT (no fire, no stars, no animation)
                    System.out.println("Fare to pay: " + String.format("%.2f", selectedRide.getFare()));
                    System.out.print("Proceed to pay? (yes/no): ");
                    String ans = sc.nextLine().trim().toLowerCase();
                    if (ans.equals("yes") || ans.equals("y")) {
                        selectedRide.markPaid();
                    } else {
                        System.out.println("Payment cancelled. Ride still active (you can pay later or cancel).");
                    }
                }
                default -> System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }

    // Safe read helpers
    private static int readInt(Scanner sc) {
        while (true) {
            try {
                String line = sc.nextLine();
                return Integer.parseInt(line.trim());
            } catch (Exception e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            try {
                String line = sc.nextLine();
                return Double.parseDouble(line.trim());
            } catch (Exception e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
