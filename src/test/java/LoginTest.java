/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.mycompany.registration;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *Unit Tests for Login and Message Classes
 * PROG5121 - Unit Testing Requirements
 * 
 * @author missmutanda
 */
public class LoginTest {
    
    
    private Login login;
    private Login.User testUser;
    
    @BeforeEach
    void setUp() {
        login = new Login();
    }
    
    // ============ USERNAME TESTS (assertEquals) ============
    
    /**
     * Test: Username is correctly formatted
     * Test Data: "kyl_1"
     * Expected: true
     */
    @Test
    void testUsernameCorrectlyFormatted() {
        assertTrue(login.checkUserName("kyl_1"), 
                   "Username 'kyl_1' should be valid (contains underscore, max 5 chars)");
    }
    
    /**
     * Test: Username incorrectly formatted
     * Test Data: "kyle!!!!!!!"
     * Expected: false
     */
    @Test
    void testUsernameIncorrectlyFormatted() {
        assertFalse(login.checkUserName("kyle!!!!!!!"), 
                    "Username 'kyle!!!!!!!' should be invalid (no underscore, too long)");
    }
    
    /**
     * Test: Username with underscore but too long
     * Expected: false
     */
    @Test
    void testUsernameTooLong() {
        assertFalse(login.checkUserName("abc_de_fg"), 
                    "Username longer than 5 characters should be invalid");
    }
    
    /**
     * Test: Username without underscore
     * Expected: false
     */
    @Test
    void testUsernameNoUnderscore() {
        assertFalse(login.checkUserName("abcde"), 
                    "Username without underscore should be invalid");
    }
    
    // ============ PASSWORD TESTS (assertEquals) ============
    
    /**
     * Test: Password meets complexity requirements
     * Test Data: "Password1!"
     * Expected: true
     */
    @Test
    void testPasswordMeetsComplexity() {
        assertTrue(login.checkPasswordComplexity("Password1!"), 
                   "Password 'Password1!' should be valid");
    }
    
    /**
     * Test: Password does not meet complexity requirements
     * Test Data: "password"
     * Expected: false
     */
    @Test
    void testPasswordNoComplexity() {
        assertFalse(login.checkPasswordComplexity("password"), 
                    "Password 'password' should be invalid (no capital, no number, no special)");
    }
    
    /**
     * Test: Password too short
     * Expected: false
     */
    @Test
    void testPasswordTooShort() {
        assertFalse(login.checkPasswordComplexity("Pass1!"), 
                    "Password shorter than 8 characters should be invalid");
    }
    
    /**
     * Test: Password missing capital letter
     * Expected: false
     */
    @Test
    void testPasswordNoCapital() {
        assertFalse(login.checkPasswordComplexity("password1!"), 
                    "Password without capital letter should be invalid");
    }
    
    /**
     * Test: Password missing number
     * Expected: false
     */
    @Test
    void testPasswordNoNumber() {
        assertFalse(login.checkPasswordComplexity("Password!"), 
                    "Password without number should be invalid");
    }
    
    /**
     * Test: Password missing special character
     * Expected: false
     */
    @Test
    void testPasswordNoSpecial() {
        assertFalse(login.checkPasswordComplexity("Password1"), 
                    "Password without special character should be invalid");
    }
    
    // ============ PHONE NUMBER TESTS (assertEquals) ============
    
    /**
     * Test: Cell phone correctly formatted
     * Test Data: "+27838968976"
     * Expected: true
     */
    @Test
    void testPhoneCorrectlyFormatted() {
        assertTrue(login.checkCellPhoneNumber("+27831234567"), 
                   "Phone number '+27831234567' should be valid");
    }
    
    /**
     * Test: Cell phone incorrectly formatted
     * Test Data: "08966553"
     * Expected: false
     */
    @Test
    void testPhoneIncorrectlyFormatted() {
        assertFalse(login.checkCellPhoneNumber("08966553"), 
                    "Phone number without international code should be invalid");
    }
    
    /**
     * Test: Phone number wrong length
     * Expected: false
     */
    @Test
    void testPhoneWrongLength() {
        assertFalse(login.checkCellPhoneNumber("+27123"), 
                    "Phone number with wrong length should be invalid");
    }
    
    /**
     * Test: Phone number doesn't start with +27
     * Expected: false
     */
    @Test
    void testPhoneNoCountryCode() {
        assertFalse(login.checkCellPhoneNumber("0831234567"), 
                    "Phone number without +27 code should be invalid");
    }
    
    // ============ REGISTRATION TESTS ============
    
    /**
     * Test: Successful registration
     */
    @Test
    void testSuccessfulRegistration() {
        String result = login.registerUser("ab_cd", "Password1!", "John", "Doe", "+27831234567");
        assertEquals("User successfully registered!", result);
    }
    
    /**
     * Test: Registration with invalid username
     */
    @Test
    void testRegistrationInvalidUsername() {
        String result = login.registerUser("invalid", "Password1!", "John", "Doe", "+27831234567");
        assertTrue(result.contains("Username is not correctly formatted"));
    }
    
    /**
     * Test: Registration with invalid password
     */
    @Test
    void testRegistrationInvalidPassword() {
        String result = login.registerUser("ab_cd", "weak", "John", "Doe", "+27831234567");
        assertTrue(result.contains("Password is not correctly formatted"));
    }
    
    /**
     * Test: Registration with invalid phone
     */
    @Test
    void testRegistrationInvalidPhone() {
        String result = login.registerUser("ab_cd", "Password1!", "John", "Doe", "0831234567");
        assertTrue(result.contains("Cell phone number incorrectly formatted"));
    }
    
    // ============ LOGIN TESTS (assertTrue/False) ============
    
    /**
     * Test: Login successful
     */
    @Test
    void testLoginSuccessful() {
        // First register a user
        login.registerUser("ab_cd", "Password1!", "John", "Doe", "+27831234567");
        // Then test login
        assertTrue(login.loginUser("ab_cd", "Password1!"));
    }
    
    /**
     * Test: Login failed - wrong password
     */
    @Test
    void testLoginFailedWrongPassword() {
        login.registerUser("ab_cd", "Password1!", "John", "Doe", "+27831234567");
        assertFalse(login.loginUser("ab_cd", "WrongPassword!"));
    }
    
    /**
     * Test: Login failed - wrong username
     */
    @Test
    void testLoginFailedWrongUsername() {
        login.registerUser("ab_cd", "Password1!", "John", "Doe", "+27831234567");
        assertFalse(login.loginUser("wrong_user", "Password1!"));
    }
}

/*
 * REFERENCES:
 * 
 * Unit Testing tutorial adapted from:
 * YouTube - PROG5121 Unit Testing Getting started
 * Date Accessed: 14/04/26
 * URL: https://www.youtube.com/watch?v=MOhiM2SXZl0
 */
