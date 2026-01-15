package app;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class App {
	
	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
		
		while(true) {
		System.out.println("/n   RentEase   ");
		System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("0. Exit");

        System.out.print("Choose an option: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            login(scanner);
        } else if (choice.equals("2")) {
                register(scanner);
        } else if (choice.equals("0")) {
            System.out.println("Goodbye!");
            break; 
        } else {
            System.out.println("Invalid choice, try again.");
        }
    }

    scanner.close();
}
    }
    
private static void register(Scanner scanner) {
    System.out.println("\n--- Customer Registration ---");
    String data = SecurityUtils.validateUserData(scanner, "CUSTOMER");
    if (data != null) {
        FileUtils.appendLine("app/users.txt", data);
        System.out.println("Customer registered successfully!");
    }
}




  

private static void login(Scanner scanner) {
    int maxAttempts = SecurityUtils.getMaxLoginAttempts();

for (int attempt = 1; attempt <= maxAttempts; attempt++) {
    System.out.println("\nLogin attempt " + attempt + " of " + maxAttempts);

    System.out.println("\n    Login    ");

    System.out.print("Username: ");
    String username = scanner.nextLine().trim();


    System.out.print("Password: ");
    String password = scanner.nextLine();
    String hashedInput = SecurityUtils.hashPassword(password);

    try (BufferedReader reader = new BufferedReader(new FileReader("app/users.txt"))) {
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length < 6) {
        continue; // Skip corrupted or incomplete lines
    }

            if (parts.length >= 4) {
                String fileUsername = parts[0];
                String fileName     = parts[1];
                String fileRole     = parts[2];
                String filePassword = parts[5];

                if (fileUsername.equals(username) && filePassword.equals(hashedInput)) {
                    System.out.println("Login successful! Welcome " + fileName + " (" + fileRole + ")");

                    if (fileRole.equalsIgnoreCase("AGENT")) {
                        agent.agentMenu(scanner, fileUsername, fileName);
                    } else if (fileRole.equalsIgnoreCase("CUSTOMER")) {
                        customer.customerMenu(scanner, fileUsername, fileName);
                    } else if (fileRole.equalsIgnoreCase("STAFF")) {
                        staff.staffMenu(scanner, fileUsername, username);
                    } else if (fileRole.equalsIgnoreCase("ADMIN")) {
                        admin.adminMenu(scanner, fileUsername, fileName);
                    }

                    return;  
                }
            }
        }

        System.out.println("Invalid username or password.");

    } catch (IOException e) {
        System.out.println("Error reading user file.");
    }

}
}
}

