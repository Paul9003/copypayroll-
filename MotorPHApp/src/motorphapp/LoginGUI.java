/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorphapp;

/**
 *
 * @author Mark Goyon
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class LoginGUI extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JComboBox<String> roleComboBox;
    
    public LoginGUI() {
        setTitle("MotorPH Payroll System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Initialize CSV file if not exists
        initializeCSVFiles();
        
        // Create components
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title
        JLabel titleLabel = new JLabel("MotorPH Payroll System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);
        
        // Role selection
        JLabel roleLabel = new JLabel("Role:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        mainPanel.add(roleLabel, gbc);
        
        String[] roles = {"Employee", "HR", "Admin"};
        roleComboBox = new JComboBox<>(roles);
        gbc.gridx = 1;
        mainPanel.add(roleComboBox, gbc);
        
        // Username
        JLabel usernameLabel = new JLabel("Username:");
        gbc.gridx = 0;
        gbc.gridy = 2;
        mainPanel.add(usernameLabel, gbc);
        
        usernameField = new JTextField(15);
        gbc.gridx = 1;
        mainPanel.add(usernameField, gbc);
        
        // Password
        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 3;
        mainPanel.add(passwordLabel, gbc);
        
        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        mainPanel.add(passwordField, gbc);
        
        // Login button
        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(70, 130, 180));
        loginButton.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(loginButton, gbc);
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Add action listener
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                authenticateUser();
            }
        });
        
        // Enter key for login
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    authenticateUser();
                }
            }
        });
    }
    
    private void initializeCSVFiles() {
        // Create users.csv if not exists
        File usersFile = new File("users.csv");
        if (!usersFile.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(usersFile))) {
                writer.println("username,password,role,employeeId");
                // Default admin user
                writer.println("admin,admin123,Admin,ADMIN001");
                writer.println("hr1,hr123,HR,HR001");
                writer.println("emp1,emp123,Employee,EMP001");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        
        // Create employees.csv if not exists
        File empFile = new File("employees.csv");
        if (!empFile.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(empFile))) {
                writer.println("employeeId,lastName,firstName,middleName,position,department,basicSalary,hourlyRate,email,phone");
                writer.println("EMP001,Dela,Cruz,Juan,Developer,IT,50000.00,300.00,juan@motorph.com,09171234567");
                writer.println("EMP002,Santos,Maria,Ana,HR Manager,HR,45000.00,280.00,maria@motorph.com,09177654321");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    private void authenticateUser() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleComboBox.getSelectedItem();
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader("users.csv"));
            String line;
            boolean authenticated = false;
            String employeeId = "";
            
            // Skip header
            reader.readLine();
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String storedUsername = parts[0].trim();
                    String storedPassword = parts[1].trim();
                    String storedRole = parts[2].trim();
                    String storedEmployeeId = parts[3].trim();
                    
                    if (storedUsername.equals(username) && 
                        storedPassword.equals(password) && 
                        storedRole.equals(role)) {
                        authenticated = true;
                        employeeId = storedEmployeeId;
                        break;
                    }
                }
            }
            reader.close();
            
            if (authenticated) {
                JOptionPane.showMessageDialog(this, "Login successful!", 
                                            "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose(); // Close login window
                
                // Open appropriate dashboard based on role
                if (role.equals("HR") || role.equals("Admin")) {
                    new HRDashboard(username, role, employeeId).setVisible(true);
                } else {
                    new EmployeeDashboard(username, role, employeeId).setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials or role", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error reading user data", 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginGUI().setVisible(true);
            }
        });
    }
}
    

