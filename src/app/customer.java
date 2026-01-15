package app;
import java.util.Scanner;
 
public class customer {

    public static void customerMenu(Scanner scanner, String username, String name) {
        while (true) {
            System.out.println("\n=== CUSTOMER MENU ===");
            System.out.println("Welcome, " + name + " (CUSTOMER)");
            System.out.println("1. View Available Cars");
            System.out.println("2. View My Profile");
            System.out.println("3. Update My Profile");
            System.out.println("0. Logout");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    viewAvailableCars();
                    break;
                case "2":
                    viewProfile(username);
                    break;
                case "3":
                    updateProfile(scanner, username);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    
    private static void viewAvailableCars() {
        System.out.println("\n=== Available Cars ===");
        FileUtils.printVehiclesByStatus("app/vehicles.txt", "available");
    }

   
    private static void viewProfile(String username) {
        System.out.println("\n=== My Profile ===");

        String[] userData = FileUtils.getUser(username);

        if (userData == null) {
            System.out.println("Error: user not found.");
            return;
        }

        System.out.println("Username: " + userData[0]);
        System.out.println("Full Name: " + userData[1]);
        System.out.println("Role: " + userData[2]);
        System.out.println("Driver License: " + userData[3]);
        System.out.println("Contact: " + userData[4]);
    }

   
    private static void updateProfile(Scanner scanner, String username) {

        String[] userData = FileUtils.getUser(username);

        if (userData == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("\n=== Update Profile ===");

        System.out.print("New Full Name (" + userData[1] + "): ");
        String newName = scanner.nextLine().trim();
        if (newName.isEmpty()) newName = userData[1];

        System.out.print("New Driver License (" + userData[3] + "): ");
        String newDL = scanner.nextLine().trim();
        if (newDL.isEmpty()) newDL = userData[3];

        System.out.print("New Contact (" + userData[4] + "): ");
        String newContact = scanner.nextLine().trim();
        if (newContact.isEmpty()) newContact = userData[4];

        System.out.print("New Password: ");
        String newPassword = scanner.nextLine().trim();
        if (newPassword.isEmpty()) {
            newPassword = userData[5];
        } else {
            newPassword = SecurityUtils.hashPassword(newPassword);
        }

        boolean updated = FileUtils.updateUser(username, newName, newDL, newContact, newPassword);

        if (updated) {
            System.out.println("Profile updated successfully!");
        } else {
            System.out.println("Failed to update profile.");
        }
    }
}
