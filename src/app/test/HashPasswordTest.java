package app.test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import app.SecurityUtils;

public class HashPasswordTest {

    @Test
    void samePassword_shouldProduceSameHash() {
        String h1 = SecurityUtils.hashPassword("abc123");
        String h2 = SecurityUtils.hashPassword("abc123");
        assertEquals(h1, h2);
        System.out.println(" Success: Same passwords produced matching hashes.");
    }

    @Test
    void differentPasswords_shouldProduceDifferentHash() {
        String h1 = SecurityUtils.hashPassword("abc123");
        String h2 = SecurityUtils.hashPassword("abc124");
        assertNotEquals(h1, h2);
        System.out.println(" Success: Different passwords produced different hashes.");
    }

    @Test
    void hashLength_shouldBe64ForSha256() {
        String h = SecurityUtils.hashPassword("abc123");
        assertEquals(64, h.length());
        System.out.println(" Success: Hash length is 64 characters for SHA-256.");
    }
}
