package app.test; 
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import app.SecurityUtils;

public class SecurityUtilsTest {

    @Test
    public void testStrongPassword() {
        boolean expected = true;
        boolean actual = SecurityUtils.isPasswordStrong("Test@1234");
        assertEquals(expected, actual);
        System.out.println(" Success: Strong password correctly identified.");
    }

    @Test
    public void testWeakPassword() {
        boolean expected = false;
        boolean actual = SecurityUtils.isPasswordStrong("test");
        assertEquals(expected, actual);
        System.out.println(" Success: Weak password correctly identified.");
    }
}
