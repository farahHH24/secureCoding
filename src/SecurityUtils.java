
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.MessageDigest;

public class SecurityUtils {
    private static int minLength = 8;
    private static boolean requireUpper   = true;
    private static boolean requireLower   = true;
    private static boolean requireDigit   = true;
    private static boolean requireSpecial = true;
    private static final String POLICY_FILE = "security.txt";
    static {
        loadPolicyFromFile();
    }

    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(password.getBytes());
            byte[] bytes = md.digest();

            StringBuilder sb = new StringBuilder();
            for (byte b : bytes)
                sb.append(String.format("%02x", b));

            return sb.toString();

        } catch (Exception e) {
            return password;
        }
    }

    private static int maxLoginAttempts = 3; 

    public static int getMaxLoginAttempts() {
        return maxLoginAttempts;
    }

    public static void setMaxLoginAttempts(int attempts) {
        if (attempts > 0 && attempts <= 10) {
            maxLoginAttempts = attempts;
            savePolicyToFile();
        }
    }

     private static void loadPolicyFromFile() {
        File f = new File(POLICY_FILE);
        if (!f.exists()) {
            savePolicyToFile(); 
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=");
                if (parts.length != 2) continue;

                String key = parts[0].trim();
                String value = parts[1].trim();

                switch (key) {
                    case "minLength":
                        minLength = Integer.parseInt(value);
                        break;
                    case "requireUpper":
                        requireUpper = Boolean.parseBoolean(value);
                        break;
                    case "requireLower":
                        requireLower = Boolean.parseBoolean(value);
                        break;
                    case "requireDigit":
                        requireDigit = Boolean.parseBoolean(value);
                        break;
                    case "requireSpecial":
                        requireSpecial = Boolean.parseBoolean(value);
                        break;
                }
            }
        } catch (IOException | NumberFormatException e) {
            
        }
    }


    private static void savePolicyToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(POLICY_FILE))) {
            writer.write("minLength=" + minLength); writer.newLine();
            writer.write("requireUpper=" + requireUpper); writer.newLine();
            writer.write("requireLower=" + requireLower); writer.newLine();
            writer.write("requireDigit=" + requireDigit); writer.newLine();
            writer.write("requireSpecial=" + requireSpecial); writer.newLine();
        } catch (IOException e) {
            System.out.println("Error writing security policy file.");
        }
    }
    

    
    public static void setPasswordPolicy(int newMinLength, boolean upper,boolean lower, boolean digit, boolean special) {
        if (newMinLength > 0) {
            minLength = newMinLength;
        }
        requireUpper   = upper;
        requireLower   = lower;
        requireDigit   = digit;
        requireSpecial = special;

        savePolicyToFile();
    }

   
    public static boolean isPasswordStrong(String password) {
        if (password == null || password.length() < minLength) {
            return false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c))      hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c))     hasDigit = true;
            else                               hasSpecial = true;
        }

        if (requireUpper   && !hasUpper)   return false;
        if (requireLower   && !hasLower)   return false;
        if (requireDigit   && !hasDigit)   return false;
        if (requireSpecial && !hasSpecial) return false;

        return true;
    }

    

    public static String passwordPolicyDescription() {
    StringBuilder sb = new StringBuilder();
    sb.append(" Password must follow these rules:\n");
    sb.append("- Minimum length: ").append(minLength).append(" characters\n");

    if (requireUpper) 
        sb.append("- Must include at least one uppercase letter (A-Z)\n");

    if (requireLower)
        sb.append("- Must include at least one lowercase letter (a-z)\n");

    if (requireDigit)
        sb.append("- Must include at least one digit (0-9)\n");

    if (requireSpecial)
        sb.append("- Must include at least one special character (!,@,#,$,%,&,*)\n");

    return sb.toString();
}


}

   



