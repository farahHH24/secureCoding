package app;
import java.util.Scanner;

public class agent{

   
    public static void agentMenu(Scanner scanner, String username, String name) {
        while (true) {
            System.out.println("\n=== RENTAL AGENT MENU ===");
            System.out.println("Welcome, " + name + " (AGENT)");
            System.out.println("1. Register Maintenance Staff");
            System.out.println("2. Add New Vehicle");
            System.out.println("3. View All Vehicles");
            System.out.println("4. Update Vehicle Status");
            System.out.println("0. Logout");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerMaintenanceStaff(scanner);
                    break;
                case "2":
                    addVehicle(scanner);
                    break;
                case "3":
                    viewVehicles();
                    break;
                case "4":
                    updateVehicleStatus(scanner);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

   
   public static void registerMaintenanceStaff(Scanner scanner) {
    System.out.println("\n--- Register Maintenance Staff ---");
    String data = SecurityUtils.validateUserData(scanner, "STAFF");
    if (data != null) {
        FileUtils.appendLine("users.txt", data);
        System.out.println("Staff registered successfully.");
    }
}
    
    public static void addVehicle(Scanner scanner) {
        System.out.println("\n=== Add New Vehicle ===");

        System.out.print("License Plate: ");
        String plate = scanner.nextLine().trim();
        if (SecurityUtils.isEmpty(plate) || !SecurityUtils.isValidLength(plate, 3, 10)) {
        System.out.println("Error: Invalid Plate. Must be between 3-10 characters.");
        return;
    }

        System.out.print("Model: ");
        String model = scanner.nextLine().trim();
        if (SecurityUtils.isEmpty(model) || model.contains(",")) {
        System.out.println("Error: Model cannot be empty or contain commas.");
        return;
    }

        System.out.print("Rental Price: ");
        String price = scanner.nextLine().trim();
        if (!SecurityUtils.isNumeric(price)) {
        System.out.println("Error: Price must be a whole number.");
        return;
    }

        System.out.print("Initial Status (available/rented/maintenance): ");
        String status = scanner.nextLine().trim();
        if (!status.equals("available") && !status.equals("rented") && !status.equals("maintenance")) {
        System.out.println("Error: Invalid status. Use available, rented, or maintenance.");
        return;
    }

        String data = plate + "," + model + "," + price + "," + status;
        FileUtils.appendLine("vehicles.txt", data);

        System.out.println("Vehicle added successfully.");
    }

   
    public static void viewVehicles() {
        System.out.println("\n=== All Vehicles ===");
        FileUtils.readFile("app/vehicles.txt");
    }

   
    public static void updateVehicleStatus(Scanner scanner) {
        System.out.println("\n=== Update Vehicle Status ===");

        System.out.print("Enter License Plate: ");
        String plate = scanner.nextLine().trim();

        System.out.print("New Status (available/rented/maintenance): ");
        String newStatus = scanner.nextLine().trim();

        FileUtils.updateVehicleStatus("app/vehicles.txt", plate, newStatus);

        System.out.println("Vehicle status updated.");
    }
}
