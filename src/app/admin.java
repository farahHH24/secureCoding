package app;
import java.util.Scanner;

public class admin {

    public static void adminMenu(Scanner scanner, String username, String name) {
        while (true) {
            System.out.println("\n=== SYSTEM ADMIN MENU ===");
            System.out.println("Welcome, " + name + " (ADMIN)");
            System.out.println("1. Add Rental Agent");
            System.out.println("2. Remove Rental Agent");
            System.out.println("3. Set password policy");
            System.out.println("4. Set login attempt limit");
            System.out.println("5. Lock/Unlock user account");
            System.out.println("0. Logout");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addAgent(scanner);
                    break;
                case "2":
                    removeAgent(scanner);
                    break;
                case "3":
                    configurePasswordPolicy(scanner);
                    break;
                case "4":
                        configureLoginAttempts(scanner);
                    break;
                case "5":
                    lockUnlock(scanner);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    
   private static void addAgent(Scanner scanner) {
    System.out.println("\n--- Add Rental Agent ---");
    String data = SecurityUtils.validateUserData(scanner, "AGENT");
    if (data != null) {
        FileUtils.appendLine("users.txt", data);
        System.out.println("Agent added successfully!");
    }
}

    
    private static void removeAgent(Scanner scanner) {
        System.out.println("\n=== Remove Rental Agent ===");

        System.out.print("Enter agent username to remove: ");
        String username = scanner.nextLine().trim();

        boolean ok = FileUtils.removeUser(username, "AGENT");

        if (ok) System.out.println("Agent removed successfully.");
        else System.out.println("Agent not found.");
    }

   
    private static void configurePasswordPolicy(Scanner scanner) {
        try {
    System.out.println("\n=== Configure Password Policy ===");

    System.out.print("Minimum length: ");
    int minLen = Integer.parseInt(scanner.nextLine().trim());

    System.out.print("Require uppercase letters? (y/n): ");
    boolean reqUpper = scanner.nextLine().trim().equalsIgnoreCase("y");

    System.out.print("Require lowercase letters? (y/n): ");
    boolean reqLower = scanner.nextLine().trim().equalsIgnoreCase("y");

    System.out.print("Require digits? (y/n): ");
    boolean reqDigit = scanner.nextLine().trim().equalsIgnoreCase("y");

    System.out.print("Require special characters? (y/n): ");
    boolean reqSpecial = scanner.nextLine().trim().equalsIgnoreCase("y");

    SecurityUtils.setPasswordPolicy(minLen, reqUpper, reqLower, reqDigit, reqSpecial);

    System.out.println("Password policy updated.");
    System.out.println(SecurityUtils.passwordPolicyDescription());
    } catch (NumberFormatException e) {
        System.out.println("Error: Please enter a valid number for the length.");
    }
}

private static void configureLoginAttempts(Scanner scanner) {
    System.out.print("\nEnter max login attempts: ");
    int attempts = Integer.parseInt(scanner.nextLine().trim());
    SecurityUtils.setMaxLoginAttempts(attempts);
    System.out.println("Max login attempts updated to " + attempts);
}


    private static void lockUnlock(Scanner scanner) {
        System.out.println("\n(Feature placeholder) User lock status updated.");
    }

    
}
