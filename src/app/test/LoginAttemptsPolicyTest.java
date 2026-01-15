package app.test; 
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import app.SecurityUtils;
public class LoginAttemptsPolicyTest {

    @Test
    void setMaxLoginAttempts_valid_shouldUpdate() {
        SecurityUtils.setMaxLoginAttempts(5);
        assertEquals(5, SecurityUtils.getMaxLoginAttempts());
        System.out.println(" Success: Max login attempts updated to 5.");
    }

    @Test
    void setMaxLoginAttempts_invalid_shouldNotUpdate() {
        int before = SecurityUtils.getMaxLoginAttempts();
        SecurityUtils.setMaxLoginAttempts(0); // invalid
        assertEquals(before, SecurityUtils.getMaxLoginAttempts());
        System.out.println(" Success: Invalid max login attempts not updated.");
    }
}
