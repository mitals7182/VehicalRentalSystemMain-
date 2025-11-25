package vehicleRentalSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RentalSystem {

    private static List<Vehicle> vehicles = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static List<VehicleBooking> vehicleBookings = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeVehicles();
main();
    }

    // MAIN MENU
    private static void main() {
        int choice;
        do {
            System.out.println("\n--- Vehicle Rental System ---");
            System.out.println("1. Show Vehicles");
            System.out.println("2. Customer Registration");
            System.out.println("3. Vehicle Booking");
            System.out.println("4. Display All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showVehicles();
                case 2 -> customerRegistration();
                case 3 -> booking();
                case 4 -> displayVehicleBooking();
                case 5 -> System.out.println("Thank you!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }

 
	

	// INITIAL VEHICLES
    private static void initializeVehicles() {
        vehicles.add(new Car("0101", "BMW", 1000));
        vehicles.add(new Bike("0301", "HONDA", 500));
        vehicles.add(new Truck("W09901", "Mahindra", 1500));
    }


    // SHOW VEHICLES
    private static void showVehicles() {
        System.out.println("\n📋 Available Vehicles:");
        for (Vehicle v : vehicles) {
            v.displayVehicle();
        }
    }
    private static void customerRegistration() {

        scanner.nextLine(); // clear buffer

        System.out.print("Enter Customer ID: ");
        String id = scanner.nextLine();

        // Check duplicate ID
        for (Customer c : customers) {
            if (c.getCustomerId().equalsIgnoreCase(id)) {
                System.out.println("Customer already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Contact: ");
        String contact = scanner.nextLine();

        // Create customer object
        Customer c = new Customer(name, id, contact, age);

        // Add to list
        customers.add(c);

        System.out.println("Customer registered successfully!");

        // Show all customers
        System.out.println("\nRegistered Customers:");
        for (Customer cust : customers) {
            cust.displayCustomer();
        }
    }

    // VEHICLE BOOKING
    private static void booking() {
        scanner.nextLine(); // clear buffer

        System.out.print("Enter Customer ID: ");
        String cid = scanner.nextLine();

        Customer customer = findCustomerById(cid);
        if (customer == null) {
            System.out.println("Customer not found. Please register first.");
            return;
        }

        System.out.print("Enter Vehicle ID: ");
        String vid = scanner.nextLine();

        Vehicle vehicle = findVehicleById(vid);
        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        System.out.print("Enter number of days: ");
        int days = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Booking ID: ");
        String bid = scanner.nextLine();

        VehicleBooking booking = new VehicleBooking(bid, customer, vehicle, days);
        vehicleBookings.add(booking);

        System.out.println("Booking Successful!");
    }

    // DISPLAY BOOKINGS
    private static void displayVehicleBooking() {
        if (vehicleBookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (VehicleBooking vb : vehicleBookings) {
            vb.displaySummary();
        }
    }
 // FIND CUSTOMER BY ID
    private static Customer findCustomerById(String cid) {
        for (Customer c : customers) {
         
			if (c.getCustomerId().equalsIgnoreCase(cid)) {
                return c;
            }
        }
        return null; // return null if not found
    }

            
        
  

    // FIND VEHICLE BY ID
    private static Vehicle findVehicleById(String vehicleId) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(vehicleId)) {
                return v;
            }
        }
        return null;
    }
}
