/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.registration;

import java.util.ArrayList;
import java.util.Random;
import java.io.*;
import org.json.simple.JSONObject;
import org.json.simple.JSONArray;

/**
 * Message Class - Handles all message operations for Part 2
 * PROG5121 Part 2 - Sending Messages
 * 
 * Learning Units Used:
 * - LU4: Loops (for generating hashes, iterating through messages)
 * - LU5: String methods (substring, toUpperCase, split, length)
 * 
 * @author missmutanda
 */

public final class message {
    
    // Message properties (Encapsulation - LU1)
    private String messageID;        // 10-digit random number
    private int messageNumber;       // Auto-incremented counter (starts at 1)
    private String recipient;        // Cell phone number of recipient
    private String messageText;      // The actual message (max 250 chars)
    private String messageHash;      // Auto-generated hash for tracking
    private String status;           // "Sent", "Stored", "Disregarded", or "Created"
    
    // Static variables shared across all Message objects
    private static int totalMessagesSent = 0;      // Counter for sent messages
    private static int nextMessageNumber = 1;      // Next available message number
    private static ArrayList<message> allMessages = new ArrayList<>();  // Stores all messages
    private static Random random = new Random();   // For generating random IDs
    
    /**
     * Constructor - Creates a new Message object
     * Called when user creates a new message
     * 
     * @param recipient The recipient's phone number
     * @param messageText The message content
     */
    public message(String recipient, String messageText) {
        this.messageNumber = nextMessageNumber++;  // Auto-increment and assign
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageID = generateMessageID();      // Generate 10-digit ID
        this.messageHash = createMessageHash();    // Create the hash
        this.status = "Created";                   // Default status
        
        // Add this message to the global list
        allMessages.add(this);
    }
    
    /**
     * Generates a random 10-digit message ID
     * LU5: Converting numbers to Strings using String.valueOf()
     * 
     * @return A 10-digit string representing the message ID
     */
    private String generateMessageID() {
        // Generate a random number between 1,000,000,000 and 9,999,999,999
        // Using long because int can't hold 10 digits (max 2.1 billion)
        long randomID = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        // Convert long to String
        return String.valueOf(randomID);
    }
    
    /**
     * Checks if Message ID is exactly 10 characters
     * LU5: String length() method
     * 
     * @return true if valid, false otherwise
     */
    public boolean checkMessageID() {
        return messageID != null && messageID.length() == 10;
    }
    
    /**
     * Checks if recipient number is valid
     * Must start with +27 and be exactly 12 characters
     * 
     * @return true if valid, false otherwise
     */
    public boolean checkRecipient() {
        return recipient != null && 
               recipient.startsWith("+27") && 
               recipient.length() == 12;
    }
    
    /**
     * Checks if message is within 250 character limit
     * LU5: String length() method
     * 
     * @return true if valid, false otherwise
     */
    public boolean checkMessageLength() {
        return messageText != null && messageText.length() <= 250;
    }
    
    /**
     * Returns detailed error message for long messages
     * Calculates exactly how many characters over the limit
     * 
     * @return Success message or error with character count
     */
    public String getMessageLengthError() {
        if (messageText == null) {
            return "No message entered.";
        }
        int excess = messageText.length() - 250;
        if (excess > 0) {
            return "Message exceeds 250 characters by " + excess + 
                   "; please reduce the size.";
        }
        return "Message ready to send.";
    }
    
    /**
     * Creates the Message Hash
     * Format: [first 2 digits of ID]:[messageNumber]:[FIRST_LAST]
     * Example: 00:1:HITONIGHT
     * 
     * LU5 String Methods used:
     * - substring() - gets first 2 digits of ID
     * - split() - splits message into words
     * - toUpperCase() - converts to uppercase
     * - length() - checks word length
     * 
     * @return The formatted message hash
     */
    public String createMessageHash() {
        // Step 1: Get first 2 digits of Message ID using substring
        String idPrefix = messageID.substring(0, 2);
        
        // Step 2: Get the message number as a string
        String msgNum = String.valueOf(messageNumber);
        
        // Step 3: Split the message into words using split() method
        // split(" ") divides the string wherever there's a space
        String[] words = messageText.split(" ");
        
        String firstWord = "";
        String lastWord = "";
        
        // LU4: If-else to handle messages with different word counts
        if (words.length > 0) {
            firstWord = words[0];                    // First word in message
            lastWord = words[words.length - 1];      // Last word in message
        }
        
        // Step 4: Convert to uppercase using toUpperCase()
        firstWord = firstWord.toUpperCase();
        lastWord = lastWord.toUpperCase();
        
        // Step 5: Take first 2 chars of first word (or whole word if shorter)
        String hashWord = firstWord;
        if (firstWord.length() >= 2) {
            hashWord = firstWord.substring(0, 2);    // Get first 2 characters
        }
        hashWord = hashWord + lastWord;               // Combine with last word
        
        // Step 6: Build the complete hash with colons as separators
        return idPrefix + ":" + msgNum + ":" + hashWord;
    }
    
    /**
     * Changes message status to "Sent" and increments global counter
     */
    public void sendMessage() {
        this.status = "Sent";
        totalMessagesSent++;
    }
    
    /**
     * Changes message status to "Stored"
     */
    public void storeMessage() {
        this.status = "Stored";
    }
    
    /**
     * Changes message status to "Disregarded"
     */
    public void disregardMessage() {
        this.status = "Disregarded";
    }
    
    /**
     * Processes user's action choice and returns appropriate message
     * LU3: Switch statement for menu choices
     * 
     * @param choice 1=Send, 2=Disregard, 3=Store
     * @return Confirmation message
     */
    public String getMessageActionMessage(int choice) {
        switch(choice) {
            case 1 -> {
                sendMessage();
                return "Message successfully sent.";
            }
            case 2 -> {
                disregardMessage();
                return "Press 0 to delete the message.";
            }
            case 3 -> {
                storeMessage();
                return "Message successfully stored.";
            }
            default -> {
                return "Invalid option selected.";
            }
        }
    }
    
    /**
     * Returns formatted string with all message information
     * Order required: Message ID, Message Hash, Recipient, Message
     * 
     * @return Formatted message details
     */
    public String printMessageDetails() {
        return "Message ID: " + messageID + "\n" +
               "Message Hash: " + messageHash + "\n" +
               "Recipient: " + recipient + "\n" +
               "Message: " + messageText + "\n" +
               "Status: " + status;
    }
    
    /**
     * Stores all messages to a JSON file
     * Research requirement from PoE instructions
     */
    public static void storeToJSON() {
        JSONArray messageArray = new JSONArray();
        
        // LU4: Enhanced for loop to iterate through all messages
        for (message msg : allMessages) {
            JSONObject msgObj = new JSONObject();
            msgObj.put("messageID", msg.messageID);
            msgObj.put("messageNumber", msg.messageNumber);
            msgObj.put("messageHash", msg.messageHash);
            msgObj.put("recipient", msg.recipient);
            msgObj.put("messageText", msg.messageText);
            msgObj.put("status", msg.status);
            messageArray.add(msgObj);
        }
        
        // Write to file using try-catch for error handling
        try (FileWriter file = new FileWriter("messages.json")) {
            file.write(messageArray.toJSONString());
            file.flush();
            System.out.println("Messages saved to messages.json");
        } catch (IOException e) {
            System.out.println("Error saving to JSON: " + e.getMessage());
        }
    }
    
    /**
     * Displays all messages that have been created
     * LU4: Enhanced for loop to iterate through ArrayList
     */
    public static void displayAllMessages() {
        if (allMessages.isEmpty()) {
            System.out.println("No messages have been created yet.");
            return;
        }
        
        System.out.println("\n=== ALL MESSAGES ===");
        // LU4: Enhanced for loop (for-each loop)
        for (message msg : allMessages) {
            System.out.println("\n--- Message " + msg.messageNumber + " ---");
            System.out.println(msg.printMessageDetails());
        }
    }
    
    /**
     * Returns the total number of messages sent
     * @return Count of messages with "Sent" status
     */
    public static int getTotalMessagesSent() {
        return totalMessagesSent;
    }
    
    /**
     * Returns the total number of messages created
     * @return Size of allMessages ArrayList
     */
    public static int getTotalMessagesCreated() {
        return allMessages.size();
    }
    
    // Getter methods for accessing private properties
    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getStatus() { return status; }
    public int getMessageNumber() { return messageNumber; }

    private static class JSONObject {

        public JSONObject() {
        }

        private void put(String messageID, String messageID0) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private void put(String messageNumber, int messageNumber0) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}