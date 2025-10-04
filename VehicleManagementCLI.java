package vista;

import modelo.Vehicle;
import proceso.VehicleOperations;

import java.util.Scanner;

public class VehicleManagementCLI {
    private final VehicleOperations operations = new VehicleOperations();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        boolean running = true;
        while (running) {
            System.out.println("\nVehicle Management System:");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Print Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Remove Vehicle");
            System.out.println("5. Sort Vehicles by Year (Asc)");
            System.out.println("6. Sort Vehicles by Year (Desc)");
            System.out.println("7. Update Vehicle Year");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> addVehicle();
                case 2 -> operations.printVehicles();
                case 3 -> searchVehicle();
                case 4 -> removeVehicle();
                case 5 -> operations.sortVehiclesByYearAsc();
                case 6 -> operations.sortVehiclesByYearDesc();
                case 7 -> updateVehicleYear();
                case 8 -> running = false;
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void addVehicle() {
        System.out.print("Enter plate: ");
        String plate = scanner.nextLine().trim();
        System.out.print("Enter brand: ");
        String brand = scanner.nextLine().trim();
        System.out.print("Enter model: ");
        String model = scanner.nextLine().trim();
        System.out.print("Enter year: ");
        int year;
        try {
            year = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            System.out.println("Invalid year. Operation cancelled.");
            return;
        }

        Vehicle vehicle = new Vehicle(plate, brand, model, year);
        operations.addVehicle(vehicle);
    }

    private void searchVehicle() {
        System.out.print("Enter plate to search: ");
        String plate = scanner.nextLine().trim();
        Vehicle v = operations.searchVehicle(plate);
        System.out.println(v != null ? "Vehicle found: " + v : "Vehicle not found.");
    }

    private void removeVehicle() {
        System.out.print("Enter plate to remove: ");
        String plate = scanner.nextLine().trim();
        boolean removed = operations.removeVehicle(plate);
        System.out.println(removed ? "Vehicle removed successfully." : "Vehicle not found.");
    }

    private void updateVehicleYear() {
        System.out.print("Enter plate to update: ");
        String plate = scanner.nextLine().trim();
        System.out.print("Enter new year: ");
        int newYear;
        try {
            newYear = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            System.out.println("Invalid year. Operation cancelled.");
            return;
        }
        boolean ok = operations.updateYear(plate, newYear);
        System.out.println(ok ? "Year updated." : "Vehicle not found.");
    }
}
