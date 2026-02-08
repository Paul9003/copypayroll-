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

public class EmployeeDialog extends JDialog {
    private JTextField idField, lastNameField, firstNameField, middleNameField;
    private JTextField positionField, departmentField, salaryField, hourlyRateField;
    private JTextField emailField, phoneField;
    private JButton saveButton, cancelButton;
    private boolean saved = false;
    private Employee employee;
    
    public EmployeeDialog(JFrame parent, String title, Employee existingEmployee) {
        super(parent, title, true);
        this.employee = existingEmployee;
        
        setSize(500, 450);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Employee ID
        gbc.gridx = 0; gbc.gridy = 0;
        mainPanel.add(new JLabel("Employee ID*:"), gbc);
        
        idField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(idField, gbc);
        
        // Last Name
        gbc.gridx = 0; gbc.gridy = 1;
        mainPanel.add(new JLabel("Last Name*:"), gbc);
        
        lastNameField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(lastNameField, gbc);
        
        // First Name
        gbc.gridx = 0; gbc.gridy = 2;
        mainPanel.add(new JLabel("First Name*:"), gbc);
        
        firstNameField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(firstNameField, gbc);
        
        // Middle Name
        gbc.gridx = 0; gbc.gridy = 3;
        mainPanel.add(new JLabel("Middle Name:"), gbc);
        
        middleNameField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(middleNameField, gbc);
        
        // Position
        gbc.gridx = 0; gbc.gridy = 4;
        mainPanel.add(new JLabel("Position*:"), gbc);
        
        positionField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(positionField, gbc);
        
        // Department
        gbc.gridx = 0; gbc.gridy = 5;
        mainPanel.add(new JLabel("Department*:"), gbc);
        
        String[] departments = {"IT", "HR", "Finance", "Operations", "Sales", "Marketing"};
        JComboBox<String> departmentCombo = new JComboBox<>(departments);
        gbc.gridx = 1;
        mainPanel.add(departmentCombo, gbc);
        
        // Basic Salary
        gbc.gridx = 0; gbc.gridy = 6;
        mainPanel.add(new JLabel("Basic Salary*:"), gbc);
        
        salaryField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(salaryField, gbc);
        
        // Hourly Rate
        gbc.gridx = 0; gbc.gridy = 7;
        mainPanel.add(new JLabel("Hourly Rate*:"), gbc);
        
        hourlyRateField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(hourlyRateField, gbc);
        
        // Email
        gbc.gridx = 0; gbc.gridy = 8;
        mainPanel.add(new JLabel("Email*:"), gbc);
        
        emailField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(emailField, gbc);
        
        // Phone
        gbc.gridx = 0; gbc.gridy = 9;
        mainPanel.add(new JLabel("Phone*:"), gbc);
        
        phoneField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(phoneField, gbc);
        
        // Populate fields if editing
        if (existingEmployee != null) {
            idField.setText(existingEmployee.getEmployeeId());
            idField.setEditable(false); // Don't allow ID change
            lastNameField.setText(existingEmployee.getLastName());
            firstNameField.setText(existingEmployee.getFirstName());
            middleNameField.setText(existingEmployee.getMiddleName());
            positionField.setText(existingEmployee.getPosition());
            departmentCombo.setSelectedItem(existingEmployee.getDepartment());
            salaryField.setText(String.valueOf(existingEmployee.getBasicSalary()));
            hourlyRateField.setText(String.valueOf(existingEmployee.getHourlyRate()));
            emailField.setText(existingEmployee.getEmail());
            phoneField.setText(existingEmployee.getPhone());
        }
        
        add(mainPanel, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        saveButton = new JButton("Save");
        cancelButton = new JButton("Cancel");
        
        saveButton.setBackground(new Color(46, 204, 113));
        saveButton.setForeground(Color.WHITE);
        cancelButton.setBackground(new Color(231, 76, 60));
        cancelButton.setForeground(Color.WHITE);
        
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Add listeners
        saveButton.addActionListener(e -> saveEmployee(departmentCombo));
        cancelButton.addActionListener(e -> dispose());
        
        // Enter key to save
        getRootPane().setDefaultButton(saveButton);
    }
    
    private void saveEmployee(JComboBox<String> departmentCombo) {
        // Validate required fields
        if (idField.getText().trim().isEmpty() ||
            lastNameField.getText().trim().isEmpty() ||
            firstNameField.getText().trim().isEmpty() ||
            positionField.getText().trim().isEmpty() ||
            salaryField.getText().trim().isEmpty() ||
            hourlyRateField.getText().trim().isEmpty() ||
            emailField.getText().trim().isEmpty() ||
            phoneField.getText().trim().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "Please fill in all required fields (*)",
                                        "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate numeric fields
        try {
            double salary = Double.parseDouble(salaryField.getText().trim());
            double hourlyRate = Double.parseDouble(hourlyRateField.getText().trim());
            
            if (salary < 0 || hourlyRate < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Salary and Hourly Rate must be positive numbers",
                                        "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate email format
        String email = emailField.getText().trim();
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address",
                                        "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Create employee object
        employee = new Employee(
            idField.getText().trim(),
            lastNameField.getText().trim(),
            firstNameField.getText().trim(),
            middleNameField.getText().trim(),
            positionField.getText().trim(),
            (String) departmentCombo.getSelectedItem(),
            Double.parseDouble(salaryField.getText().trim()),
            Double.parseDouble(hourlyRateField.getText().trim()),
            emailField.getText().trim(),
            phoneField.getText().trim()
        );
        
        saved = true;
        dispose();
    }
    
    public boolean isSaved() {
        return saved;
    }
    
    public Employee getEmployee() {
        return employee;
    }
}

