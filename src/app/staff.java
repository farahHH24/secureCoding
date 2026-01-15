package app;
import java.util.Scanner;

public class staff {

    public static void staffMenu(Scanner scanner, String username, String name) {
        while (true) {
            System.out.println("\n=== MAINTENANCE STAFF MENU ===");
            System.out.println("Welcome, " + name + " (STAFF)");
            System.out.println("1. View vehicles in maintenance");
            System.out.println("2. Update vehicle status (available / maintenance)");
            System.out.println("0. Logout");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                viewMaintenanceVehicles();
            } else if (choice.equals("2")) {
                updateVehicleStatusStaff(scanner);
            } else if (choice.equals("0")) {
                System.out.println("Logging out from staff menu...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

   
    private static void viewMaintenanceVehicles() {
        System.out.println("\n=== Vehicles in Maintenance ===");
        FileUtils.printVehiclesByStatus("app/vehicles.txt", "maintenance");
    }

    
    private static void updateVehicleStatusStaff(Scanner scanner) {
        System.out.println("\n=== Update Vehicle Status (Staff) ===");

        System.out.print("Enter license plate: ");
        String plate = scanner.nextLine().trim();

        System.out.print("New status (available / maintenance): ");
        String newStatus = scanner.nextLine().trim().toLowerCase();

        if (!newStatus.equals("available") && !newStatus.equals("maintenance")) {
            System.out.println("Staff can only set status to 'available' or 'maintenance'.");
            return;
        }

        boolean ok = FileUtils.updateVehicleStatus("app/vehicles.txt", plate, newStatus);

        if (ok) {
            System.out.println("Vehicle status updated successfully.");
        } else {
            System.out.println("Vehicle not found or error happened.");
        }
    }
}
