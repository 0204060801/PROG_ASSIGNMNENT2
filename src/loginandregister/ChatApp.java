/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loginandregister;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_Lab
 */
public class ChatApp {
    private static final String USER_FILE = "users.txt";
    private static final Map<String, String> users = new HashMap<>();

    public static void main(String[] args) {
        loadUsers();
        mainMenu();
    }

    private static void mainMenu() {
        while (true) {
            String option = JOptionPane.showInputDialog(
                    "Welcome to QuickChat Login System\n\n"
                    + "Choose an option:\n"
                    + "1) Register\n"
                    + "2) Login\n"
                    + "3) Exit");

            if (option == null) {
                break;
            }

            switch (option) {
                case "1":
                    registerUser();
                    break;
                case "2":
                    if (loginUser()) {
                        JOptionPane.showMessageDialog(null,
                                "Login successful! Launching QuickChat...");
                        // Here you will connect to Part 2 later (QuickChatApp)
                        System.exit(0);
                    }
                    break;
                case "3":
                    JOptionPane.showMessageDialog(null, "Goodbye!");
                    System.exit(0);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid choice. Try again.");
            }
        }
    }

    private static void registerUser() {
        String username = JOptionPane.showInputDialog("Enter a username:");
        if (username == null || username.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Username cannot be empty.");
            return;
        }

        if (users.containsKey(username)) {
            JOptionPane.showMessageDialog(null, "Username already exists. Try another.");
            return;
        }

        String password = JOptionPane.showInputDialog("Enter a password:");
        if (password == null || password.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Password cannot be empty.");
            return;
        }

        users.put(username, password);
        saveUsers();
        JOptionPane.showMessageDialog(null, "Registration successful! You can now log in.");
    }

    private static boolean loginUser() {
        String username = JOptionPane.showInputDialog("Enter your username:");
        String password = JOptionPane.showInputDialog("Enter your password:");

        if (username == null || password == null) {
            return false;
        }

        if (users.containsKey(username) && users.get(username).equals(password)) {
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Invalid credentials. Please try again.");
            return false;
        }
    }

    private static void loadUsers() {
        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    users.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            // file may not exist yet — that's fine
        }
    }

    private static void saveUsers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE))) {
            for (Map.Entry<String, String> entry : users.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving user data.");
        }
    }
}
