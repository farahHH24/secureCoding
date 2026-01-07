
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class App {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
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
    
private static void register(Scanner scanner) {
    System.out.println("\n    Customer Registration    ");

    System.out.print("Choose a username: ");
    String username = scanner.nextLine().trim();

    if (FileUtils.userExists(username)  ) {
        System.out.println("Username already taken.");
        return;
    }

    System.out.print("Full Name: ");
    String name = scanner.nextLine().trim();

    System.out.print("Driver License: ");
    String driverLicense = scanner.nextLine().trim();

    System.out.print("Contact Number: ");
    String contact = scanner.nextLine().trim();
    System.out.println(SecurityUtils.passwordPolicyDescription());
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
    String hashedPassword = SecurityUtils.hashPassword(password);


    String data = username + "," + name + ",CUSTOMER," +
                  driverLicense + "," + contact + "," + hashedPassword;

    FileUtils.appendLine("users.txt", data);

    System.out.println("Customer registered successfully!");
}


private static void saveUsers(User user) {
	try(BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true))){
	String line = user.getUsername() + "," +user.getName() + "," 
				  + user.getRole() + "," + user.getPassword();
	writer.write(line);
	writer.newLine();
	}catch(IOException e) {
    System.out.println("Error saving user to file.");

	}
}		

private static boolean userExists(String username) {
	try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 1 && parts[0].equals(username)) {
                return true;
            }
        }

    } catch (IOException e) { /////////########
        // File does not exist yet → no users
    }

    return false;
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

    try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");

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

