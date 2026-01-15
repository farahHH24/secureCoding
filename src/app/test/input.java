package app.test;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import app.SecurityUtils;

public class input {

   

    @Test
    public void testEmptyUsername() {
        boolean expected = true;
        boolean actual = SecurityUtils.isEmpty("");
        assertEquals(expected, actual);
        System.out.println("Success: Empty string correctly identified.");
    }

    @Test
    public void testInvalidDriverLicenseLength() {
        boolean expected = false;
        // Testing a license that is too short (min is 5)
        boolean actual = SecurityUtils.isValidDriverLicense("123", 5, 15);
        assertEquals(expected, actual);
        System.out.println("Success: Short license correctly rejected.");
    }

    @Test
    public void testInvalidContactNumber() {
        boolean expected = false;
        // Testing a contact number that is not exactly 10 digits
        boolean actual = SecurityUtils.isNumeric("12345") && SecurityUtils.isValidLength("12345", 10, 10);
        assertEquals(expected, actual);
        System.out.println("Success: Invalid contact number correctly rejected.");
    }
}