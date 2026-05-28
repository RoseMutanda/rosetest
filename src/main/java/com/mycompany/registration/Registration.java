/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registration;

import java.util.ArrayList;

/**
 *Login Class - Handles user registration and authentication
 * PROG5121 Part 1 - Registration and Login Feature
 * 
 * Learning Units Used:
 * - LU1: Classes, methods, OOP concepts
 * - LU3: Decision structures (if-else)
 * - LU5: String methods (contains, length, matches)
 * 
 * @author missmutanda
 */
public class Registration {

    // Inner class to store user information
    public static class User {
        private String username;
        private String password;
        private String firstName;
        private String lastName;
        private String phoneNumber;
        
        public User(String username, String password, String firstName, 
                    String lastName, String phoneNumber) {
            this.username = username;
            this.password = password;
            this.firstName = firstName;
            this.lastName = lastName;
            this.phoneNumber = phoneNumber;
        }
        
        // Getters
        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getFirstName() { return firstName; }
        public String getLastName() { return lastName; }
        public String getPhoneNumber() { return phoneNumber; }
    }
    
    // List to store all registered users
    private ArrayList<User> users = new ArrayList<>();
    private User currentLoggedInUser = null;
    
    /**
     * Method 1: checkUserName()
     * Checks if username contains underscore (_) and is max 5 characters long
     * 
     * @param username The username to validate
     * @return true if valid, false otherwise
     */
    public boolean checkUserName(String username) {
        // Using String methods from LU5
        if (username == null) {
            return false;
        }
        // contains() checks for underscore, length() checks size
        return username.contains("_") && username.length() <= 5;
    }
    
    /**
     * Method 2: checkPasswordComplexity()
     * Password must have:
     * - At least 8 characters
     * - Contains a capital letter
     * - Contains a number
     * - Contains a special character
     * 
     * @param password The password to validate
     * @return true if valid, false otherwise
     */
    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        // LU4: Loop through each character in the string
        // LU5: charAt() method to get each character
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            
            // Check for capital letter (A-Z)
            if (c >= 'A' && c <= 'Z') {
                hasCapital = true;
            }
            // Check for number (0-9)
            else if (c >= '0' && c <= '9') {
                hasNumber = true;
            }
            // Check for special character (not letter or number)
            else if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9'))) {
                hasSpecial = true;
            }
        }
        
        // All three conditions must be true (LU3: AND operator)
        return hasCapital && hasNumber && hasSpecial;
    }
    
    /**
     * Method 3: checkCellPhoneNumber()
     * Validates South African phone number with international code
     * Format: +27 followed by 9 digits (total 12 characters)
     * 
     * @param phoneNumber The phone number to validate
     * @return true if valid, false otherwise
     */
    public boolean checkCellPhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            return false;
        }
        // startsWith() checks for international code (LU5)
        // length() checks total characters
        // matches() uses regex for pattern matching (LU5)
        return phoneNumber.startsWith("+27") && 
               phoneNumber.length() == 12 && 
               phoneNumber.matches("^\\+27[0-9]{9}$");
    }
    
    /**
     * Method 4: registerUser()
     * Validates all inputs and registers the user if valid
     * 
     * @param username The username
     * @param password The password
     * @param firstName User's first name
     * @param lastName User's last name
     * @param phoneNumber User's phone number
     * @return Appropriate message based on validation result
     */
    public String registerUser(String username, String password, String firstName,
                               String lastName, String phoneNumber) {
        
        // LU3: Multiple if-else statements for validation
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that " +
                   "your username contains an underscore and is no more than " +
                   "five characters in length.";
        }
        
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that " +
                   "the password contains at least eight characters, a capital " +
                   "letter, a number, and a special character.";
        }
        
        if (!checkCellPhoneNumber(phoneNumber)) {
            return "Cell phone number incorrectly formatted or does not contain " +
                   "international code.";
        }
        
        // Check if username already exists
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return "Username already exists. Please choose a different username.";
            }
        }
        
        // All valid - register the user
        User newUser = new User(username, password, firstName, lastName, phoneNumber);
        users.add(newUser);
        
        return "User successfully registered!";
    }
    
    /**
     * Method 5: loginUser()
     * Verifies if the entered credentials match a registered user
     * 
     * @param username The entered username
     * @param password The entered password
     * @return true if login successful, false otherwise
     */
    public boolean loginUser(String username, String password) {
        // LU4: Loop through all registered users
        for (User user : users) {
            // LU5: Use .equals() NOT == for string comparison
            if (user.getUsername().equals(username) && 
                user.getPassword().equals(password)) {
                currentLoggedInUser = user;
                return true;
            }
        }
        return false;
    }
    
    /**
     * Method 6: returnLoginStatus()
     * Returns the appropriate message after login attempt
     * 
     * @param username The entered username
     * @param password The entered password
     * @return Welcome message or error message
     */
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + currentLoggedInUser.getFirstName() + " " + 
                   currentLoggedInUser.getLastName() + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    /**
     * Get the currently logged in user
     * @return The logged in User object or null
     */
    public User getCurrentLoggedInUser() {
        return currentLoggedInUser;
    }
    
    /**
     * Check if any user is logged in
     * @return true if a user is logged in
     */
    public boolean isUserLoggedIn() {
        return currentLoggedInUser != null;
    }
    
    /**
     * Logout the current user
     */
    public void logout() {
        currentLoggedInUser = null;
    }
}

/*
 * REFERENCES:
 * 
 * Password validation logic adapted from:
 * StackOverflow - Regular expression to check if password is 8 characters 
 * including one uppercase letter, one special character and alphanumeric characters
 * Date Accessed: 03/04/26
 * URL: https://stackoverflow.com/questions/9477906/regular-expression-to-check-if-password-is-8-characters-including-1-uppercase-l
 * 
 * Login method concept adapted from:
 * YouTube - Lesson 11 The Power of IF - Building a simple login script using IF in Java
 * Date Accessed: 20/03/26
 * URL: https://www.youtube.com/watch?v=U-xuaERgzIw&t=11s
 */
