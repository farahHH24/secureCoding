package app;
import java.io.*;

/*public class FileUtils {

    public static void appendLine(String filename, String text) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing to " + filename);
        }
    }

    public static boolean userExists(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(username)) return true;
            }
        } catch (IOException ignored) {}
        return false;
    }
    
    public static void readFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

     public static boolean updateVehicleStatus(String filename,
                                              String plate,
                                              String newStatus) {
        File original = new File(filename);
        File tempFile = new File("temp_" + filename);

        boolean updated = false;

        try (
            BufferedReader reader = new BufferedReader(new FileReader(original));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
        ) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[0].equals(plate)) {
                    // plate,model,price,oldStatus -> change status only
                    line = parts[0] + "," + parts[1] + "," + parts[2] + "," + newStatus;
                    updated = true;
                }
                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error updating vehicle status.");
            return false;
        }

        
        if (!original.delete()) {
            System.out.println("Could not delete old " + filename);
            return false;
        }
        if (!tempFile.renameTo(original)) {
            System.out.println("Could not rename temp file.");
            return false;
        }

        return updated;
    }
    public static void printVehiclesByStatus(String filename, String wantedStatus) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String plate  = parts[0];
                    String model  = parts[1];
                    String price  = parts[2];
                    String status = parts[3];

                    if (status.equalsIgnoreCase(wantedStatus)) {
                        System.out.println(plate + " - " + model +
                                           " | price: " + price +
                                           " | status: " + status);
                        found = true;
                    }
                }
            }

            if (!found) {
                System.out.println("No vehicles with status: " + wantedStatus);
            }

        } catch (IOException e) {
            System.out.println("Error reading " + filename);
        }
    }

    public static boolean removeUser(String username, String requiredRole) {
    File original = new File("users.txt");
    File temp = new File("temp_users.txt");

    boolean removed = false;

    try (
        BufferedReader reader = new BufferedReader(new FileReader(original));
        BufferedWriter writer = new BufferedWriter(new FileWriter(temp))
    ) {
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");

           
            if (parts.length >= 3) {
                String fileUser = parts[0];
                String fileRole = parts[2];

                
                if (fileUser.equals(username) && fileRole.equals(requiredRole)) {
                    removed = true;
                    continue;
                }
            }

            writer.write(line);
            writer.newLine();
        }

    } catch (IOException e) {
        return false;
    }

    original.delete();
    temp.renameTo(original);

    return removed;
}

public static String[] getUser(String username) {
    try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length >= 6 && parts[0].equals(username)) {
                return parts;
            }
        }
    } catch (IOException e) {
        System.out.println("Error reading user file.");
    }
    return null;
}

public static boolean updateUser(String username,String newName,String newDL,String newContact,String newPassword) {

    File original = new File("users.txt");
    File temp = new File("temp_users.txt");

    boolean updated = false;

    try (
        BufferedReader reader = new BufferedReader(new FileReader(original));
        BufferedWriter writer = new BufferedWriter(new FileWriter(temp))
    ) {
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");

            
            if (parts.length >= 6 && parts[0].equals(username)) {
                line = parts[0] + "," +
                       newName + "," +
                       parts[2] + "," +        
                       newDL + "," +
                       newContact + "," +
                       newPassword;
                updated = true;
            }

            writer.write(line);
            writer.newLine();
        }

    } catch (IOException e) {
        System.out.println("Error updating user.");
        return false;
    }

    original.delete();
    temp.renameTo(original);

    return updated;
}

}*/






public class FileUtils {

    private static final String USER_FILE = "app/users.txt";

    // CENTRAL HELPER: Handles all searching to stop 6-9 line duplications
    private static String[] findRecord(String filename, String id, int idIndex, int minLength) {
        File file = new File(filename);
        if (!file.exists()) return null;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= minLength && parts[idIndex].equals(id)) return parts;
            }
        } catch (IOException e) { System.err.println("Error: " + e.getMessage()); }
        return null;
    }

    public static void appendLine(String filename, String text) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException e) { System.out.println("Error writing to " + filename); }
    }

    public static boolean userExists(String username) {
        return findRecord(USER_FILE, username, 0, 1) != null;
    }

    public static String[] getUser(String username) {
        return findRecord(USER_FILE, username, 0, 6);
    }

    // Displays vehicles based on their status (e.g., AVAILABLE)
    public static void printVehiclesByStatus(String filename, String wantedStatus) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[3].equalsIgnoreCase(wantedStatus)) {
                    System.out.println(parts[0] + " - " + parts[1] + " | price: " + parts[2]);
                    found = true;
                }
            }
            if (!found) System.out.println("No vehicles with status: " + wantedStatus);
        } catch (IOException e) { System.out.println("Error reading " + filename); }
    }

    // Safely removes a user using a temporary file
    public static boolean removeUser(String username, String requiredRole) {
        File original = new File(USER_FILE);
        File temp = new File("app/temp_users.txt");
        boolean removed = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(original));
             BufferedWriter writer = new BufferedWriter(new FileWriter(temp))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3 && parts[0].equals(username) && parts[2].equals(requiredRole)) {
                    removed = true;
                    continue; // Skip writing this line to "delete" it
                }
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) { return false; }

        return finalizeFileUpdate(original, temp, removed);
    }

    // Updates existing user data
    public static boolean updateUser(String username, String newName, String newDL, String newContact, String newPassword) {
        File original = new File(USER_FILE);
        File temp = new File("app/temp_users.txt");
        boolean updated = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(original));
             BufferedWriter writer = new BufferedWriter(new FileWriter(temp))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6 && parts[0].equals(username)) {
                    line = parts[0] + "," + newName + "," + parts[2] + "," + newDL + "," + newContact + "," + newPassword;
                    updated = true;
                }
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) { return false; }

        return finalizeFileUpdate(original, temp, updated);
    }

    // Logic helper to swap the temp file with the original, preventing 9-line duplication
    private static boolean finalizeFileUpdate(File original, File temp, boolean success) {
        if (original.delete()) {
            return temp.renameTo(original) && success;
        }
        return false;
    }
    public static void readFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

     public static boolean updateVehicleStatus(String filename,
                                              String plate,
                                              String newStatus) {
        File original = new File(filename);
        File tempFile = new File("temp_" + filename);

        boolean updated = false;

        try (
            BufferedReader reader = new BufferedReader(new FileReader(original));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))
        ) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[0].equals(plate)) {
                    // plate,model,price,oldStatus -> change status only
                    line = parts[0] + "," + parts[1] + "," + parts[2] + "," + newStatus;
                    updated = true;
                }
                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error updating vehicle status.");
            return false;
        }

        
        if (!original.delete()) {
            System.out.println("Could not delete old " + filename);
            return false;
        }
        if (!tempFile.renameTo(original)) {
            System.out.println("Could not rename temp file.");
            return false;
        }

        return updated;
    }
  
}