package loginandregister;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login {

    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellphone;

    // ================== CONSTRUCTORS ==================
    public Login(String firstName, String lastName, String username, String password, String cellphone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellphone = cellphone;
    }

    public Login() {
        this.firstName = "";
        this.lastName = "";
        this.username = "";
        this.password = "";
        this.cellphone = "";
    }

    // ================== GETTERS ==================
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getCellphone() {
        return cellphone;
    }

    // ================== SETTERS ==================
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCellphone(String cellphone) {
        this.cellphone = cellphone;
    }

    // ================== VALIDATION METHODS ==================
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        return password.length() >= 8 &&
               password.matches(".*[A-Z].*") &&
               password.matches(".*\\d.*") &&
               password.matches(".*[@#$%^&+=!].*");
    }

    public boolean checkCellPhoneNumber() {
        return cellphone.startsWith("+27") && cellphone.length() == 12 && cellphone.matches("\\+27\\d{9}");
    }

    // ================== REGISTRATION ==================
    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted";
        }
        if (!checkCellPhoneNumber()) {
            return "Cellphone number incorrectly formatted";
        }
        return "User registered successfully!";
    }

    // ================== LOGIN ==================
    public boolean loginUser(String enteredUser, String enteredPass) {
        return enteredUser.equals(username) && enteredPass.equals(password);
    }

    public String returnLoginStatus(String enteredUser, String enteredPass) {
        if (loginUser(enteredUser, enteredPass)) {
            return "Welcome " + firstName + " " + lastName + ", it is great to see you";
        } else {
            return "Username or password incorrect, please try again";
        }
    }

    // ================== TOSTRING ==================
    @Override
    public String toString() {
        return firstName + " " + lastName;
    }

    // ================== GUI FOR LOGIN SYSTEM ==================

    public static void main(String[] args) {
        // Create a Login object for testing
        Login user = new Login("John", "Doe", "j_doe", "Password123!", "+27812345678");

        // Creating frame
        JFrame frame = new JFrame("Login System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);  // Center the frame
        frame.setLayout(new BorderLayout());

        // Panel for form inputs
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2));

        // Username and Password Fields
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField(20);
        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField(20);

        // Login Status Label
        JLabel statusLabel = new JLabel("", JLabel.CENTER);

        // Login Button
        JButton loginButton = new JButton("Login");

        // Register Button
        JButton registerButton = new JButton("Register");

        // Add components to the panel
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(registerButton);
        frame.add(panel, BorderLayout.CENTER);
        frame.add(statusLabel, BorderLayout.SOUTH);

        // Handle Login button click
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String enteredUsername = usernameField.getText();
                String enteredPassword = new String(passwordField.getPassword());
                String loginStatus = user.returnLoginStatus(enteredUsername, enteredPassword);
                statusLabel.setText(loginStatus);
            }
        });

        // Handle Register button click
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String enteredUsername = usernameField.getText();
                String enteredPassword = new String(passwordField.getPassword());
                String registrationStatus = user.registerUser();
                statusLabel.setText(registrationStatus);
            }
        });

        // Display the frame
        frame.setVisible(true);
    }
}