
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
        System.out.println("\n=== Register Maintenance Staff ===");

        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        if (FileUtils.userExists(username)) {
            System.out.println("Username already exists.");
            return;
        }

        System.out.print("Full name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Driver License: ");
        String driverLicense = scanner.nextLine().trim();

        System.out.print("Contact Number: ");
        String contact = scanner.nextLine().trim();
        String password;
        while (true) {
    System.out.print("Choose a password: ");
    password = scanner.nextLine();

    if (SecurityUtils.isPasswordStrong(password)) {
        break;
    } else {
        System.out.println("Weak password.");
        System.out.println(SecurityUtils.passwordPolicyDescription());
    }
}

        // Secure  hashing
        String hashedPassword = SecurityUtils.hashPassword(password);

        String data = username + "," + name + ",STAFF," + driverLicense + "," + contact + "," + hashedPassword;
        FileUtils.appendLine("users.txt", data);

        System.out.println("Maintenance staff registered successfully.");
    }

    
    public static void addVehicle(Scanner scanner) {
        System.out.println("\n=== Add New Vehicle ===");

        System.out.print("License Plate: ");
        String plate = scanner.nextLine().trim();

        System.out.print("Model: ");
        String model = scanner.nextLine().trim();

        System.out.print("Rental Price: ");
        String price = scanner.nextLine().trim();

        System.out.print("Initial Status (available/rented/maintenance): ");
        String status = scanner.nextLine().trim();

        String data = plate + "," + model + "," + price + "," + status;
        FileUtils.appendLine("vehicles.txt", data);

        System.out.println("Vehicle added successfully.");
    }

   
    public static void viewVehicles() {
        System.out.println("\n=== All Vehicles ===");
        FileUtils.readFile("vehicles.txt");
    }

   
    public static void updateVehicleStatus(Scanner scanner) {
        System.out.println("\n=== Update Vehicle Status ===");

        System.out.print("Enter License Plate: ");
        String plate = scanner.nextLine().trim();

        System.out.print("New Status (available/rented/maintenance): ");
        String newStatus = scanner.nextLine().trim();

        FileUtils.updateVehicleStatus("vehicles.txt", plate, newStatus);

        System.out.println("Vehicle status updated.");
    }
}
