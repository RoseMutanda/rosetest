/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.registration;

import java.util.Scanner;

/**
 ** QuickChatApp - Main Console Application
 * PROG5121 Part 1 + Part 2 - Complete Chat Application
 * 
 * Learning Units Used:
 * - LU1: Classes, methods, OOP concepts
 * - LU3: Decision structures (if-else, switch)
 * - LU4: Loops (while, for, enhanced for)
 * - LU5: String methods, String to number conversion
 *
 * @author missmutanda
 */
public class chatapp {
    
    
    // Scanner for reading user input
    private static Scanner scanner = new Scanner(System.in);
    
    // Login system object (Part 1)
    private static Login loginSystem = new Login();
    
    /**
     * Main method - Entry point of the application
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     QUICKCHAT APPLICATION v2.0");
        System.out.println("     PROG5121 - Part 1 & Part 2");
        System.out.println("========================================");
        System.out.println("Learning Units: LU4 (Loops) & LU5 (Strings)\n");
        
        // ============ PART 1: REGISTRATION AND LOGIN ============
        
        // Step 1: Register a new user
        if (!handleRegistration()) {
            System.out.println("Registration failed. Exiting application.");
            return;
        }
        
        // Step 2: Login with the registered account
        if (!handleLogin()) {
            System.out.println("Login failed. Exiting application.");
            return;
        }
        
        // ============ PART 2: SENDING MESSAGES ============
        
        // Step 3: Welcome message after successful login
        System.out.println("\nWelcome to QuickChat!");
        
        // Step 4: Ask how many messages they want to create
        int numMessages = getNumberOfMessages();
        
        // Step 5: Main menu loop (runs until user quits)
        boolean running = true;
        
        // LU4: While loop for main menu
        while (running) {
            displayMenu();
            String choice = scanner.nextLine();
            
            // LU3: Switch statement for menu options
            switch(choice) {
                case "1" -> // Send messages feature (Part 2)
                    sendMessages(numMessages);
                case "2" -> {
                    // Coming Soon feature
                    System.out.println("\nThis feature is currently in development.");
                    System.out.println("Coming Soon.");
                }
                case "3" -> {
                    // Quit application
                    System.out.println("\nThank you for using QuickChat. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }
        
        // Close scanner to prevent resource leak
        scanner.close();
    }
    
    /**
     * Displays the main menu options
     */
    private static void displayMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
        System.out.print("Choose an option: ");
    }
    
    /**
     * PART 1: Handles user registration
     * Gets all required information from the user
     * 
     * @return true if registration successful, false otherwise
     */
    private static boolean handleRegistration() {
        System.out.println("=== REGISTRATION ===");
        System.out.println("Please create your account.\n");
        
        // Get username
        System.out.print("Enter username (must contain '_' and be max 5 chars): ");
        String username = scanner.nextLine();
        
        // Get password
        System.out.print("Enter password (8+ chars, capital, number, special char): ");
        String password = scanner.nextLine();
        
        // Get first name
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();
        
        // Get last name
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();
        
        // Get phone number
        System.out.print("Enter cell phone number (format: +27XXXXXXXXX): ");
        String phoneNumber = scanner.nextLine();
        
        // Attempt registration
        String result;
        result = loginSystem.registerUser(username, password, firstName,
                lastName, phoneNumber);
        System.out.println("\n" + result);
        
        return result.equals("User successfully registered!");
    }
    
    /**
     * PART 1: Handles user login with retry attempts
     * Allows up to 3 login attempts
     * 
     * @return true if login successful, false otherwise
     */
    private static boolean handleLogin() {
        System.out.println("\n=== LOGIN ===");
        System.out.println("Please login to continue.\n");
        
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;
        
        // LU4: While loop for login attempts
        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            
            String status = loginSystem.returnLoginStatus(username, password);
            System.out.println(status);
            
            if (loginSystem.isUserLoggedIn()) {
                return true;
            }
            
            attempts++;
            if (attempts < MAX_ATTEMPTS) {
                System.out.println("\nAttempts remaining: " + (MAX_ATTEMPTS - attempts));
            }
        }
        
        return false;
    }
    
    /**
     * PART 2: Gets the number of messages from the user
     * LU5: Converts String to int using Integer.parseInt()
     * LU4: While loop for input validation
     * 
     * @return The number of messages to create
     */
    private static int getNumberOfMessages() {
        int numMessages = 0;
        boolean valid = false;
        
        // LU4: While loop until valid input is received
        while (!valid) {
            System.out.print("\nHow many messages would you like to create? ");
            try {
                // LU5: Convert String to int
                numMessages = Integer.parseInt(scanner.nextLine());
                if (numMessages > 0) {
                    valid = true;
                } else {
                    System.out.println("Please enter a positive number.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        
        return numMessages;
    }
    
    /**
     * PART 2: Sends messages - Main feature of Part 2
     * LU4: For loop to create multiple messages
     * LU5: String validation for recipient and message
     * 
     * @param numMessages The number of messages to create
     */
    private static void sendMessages(int numMessages) {
        System.out.println("\n=== CREATE MESSAGES ===");
        System.out.println("You can create up to " + numMessages + " message(s).\n");
        
        // LU4: For loop - runs exactly numMessages times
        for (int i = 1; i <= numMessages; i++) {
            System.out.println("--- Message " + i + " of " + numMessages + " ---");
            
            // Get valid recipient phone number
            String recipient = getValidRecipient();
            
            // Get valid message text (max 250 chars)
            String messageText = getValidMessage();
            
            // Create the Message object
            message newMessage = new message(recipient, messageText);
            
            // Display auto-generated information
            System.out.println("\n✓ Message created!");
            System.out.println("  Message ID: " + newMessage.getMessageID());
            System.out.println("  Message Hash: " + newMessage.getMessageHash());
            
            // Get user's action choice (Send/Store/Disregard)
            int action = getMessageAction();
            
            // Process the action and display result
            String actionResult = newMessage.getMessageActionMessage(action);
            System.out.println("\n" + actionResult);
            
            // Display full message details
            System.out.println("\n--- Message Details ---");
            System.out.println(newMessage.printMessageDetails());
            System.out.println();
        }
        
        // Display summary after all messages are processed
        displaySummary();
    }
    
    /**
     * PART 2: Gets a valid recipient phone number from the user
     * LU4: While loop for validation
     * LU5: String methods (startsWith, length, matches)
     * 
     * @return Valid phone number string
     */
    private static String getValidRecipient() {
        String recipient = "";
        boolean valid = false;
        
        // LU4: While loop until valid phone number is entered
        while (!valid) {
            System.out.print("Enter recipient cell number (+27XXXXXXXXX): ");
            recipient = scanner.nextLine();
            
            // Validate phone number format
            if (recipient.startsWith("+27") && recipient.length() == 12) {
                valid = true;
            } else {
                System.out.println("✗ Cell phone number is incorrectly formatted or " +
                                   "does not contain an international code.");
                System.out.println("  Please use format: +27 followed by 9 digits\n");
            }
        }
        
        return recipient;
    }
    
    /**
     * PART 2: Gets a valid message from the user (max 250 characters)
     * LU4: While loop for validation
     * LU5: String length() method
     * 
     * @return Valid message string
     */
    private static String getValidMessage() {
        String message = "";
        boolean valid = false;
        
        // LU4: While loop until valid message is entered
        while (!valid) {
            System.out.print("Enter your message (max 250 characters): ");
            message = scanner.nextLine();
            
            if (message.length() <= 250) {
                valid = true;
            } else {
                int excess = message.length() - 250;
                System.out.println("✗ Message exceeds 250 characters by " + excess + 
                                   " characters.");
                System.out.println("  Please shorten your message and try again.\n");
            }
        }
        
        return message;
    }
    
    /**
     * PART 2: Gets user's action choice (Send, Store, or Disregard)
     * LU3: Switch statement for menu
     * LU4: While loop for validation
     * 
     * @return 1=Send, 2=Disregard, 3=Store
     */
    private static int getMessageAction() {
        int action = 0;
        boolean valid = false;
        
        // LU4: While loop until valid choice is entered
        while (!valid) {
            System.out.println("\nWhat would you like to do with this message?");
            System.out.println("  1) Send Message");
            System.out.println("  2) Disregard Message");
            System.out.println("  3) Store Message to send later");
            System.out.print("Choose option (1-3): ");
            
            try {
                action = Integer.parseInt(scanner.nextLine());
                if (action >= 1 && action <= 3) {
                    valid = true;
                } else {
                    System.out.println("Please choose 1, 2, or 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number (1, 2, or 3).");
            }
        }
        
        return action;
    }
    
    /**
     * PART 2: Displays summary after all messages are processed
     * Shows totals and optionally all messages
     */
    private static void displaySummary() {
        System.out.println("\n========================================");
        System.out.println("              SUMMARY");
        System.out.println("========================================");
        System.out.println("Total messages created: " + message.getTotalMessagesCreated());
        System.out.println("Total messages sent: " + message.getTotalMessagesSent());
        
        // Ask if user wants to see all messages
        System.out.print("\nWould you like to see all messages? (yes/no): ");
        String showAll = scanner.nextLine().toLowerCase();
        
        if (showAll.equals("yes") || showAll.equals("y")) {
            message.displayAllMessages();
        }
        
        // Save messages to JSON file
        message.storeToJSON();
    }
}