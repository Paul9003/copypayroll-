/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorphapp;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author Mark Goyon
 */
public class EmployeeDashboard extends JFrame {
    private String currentUser;
    private String userRole;
    private String userEmployeeId;
    
    public EmployeeDashboard(String username, String role, String employeeId) {
        this.currentUser = username;
        this.userRole = role;
        this.userEmployeeId = employeeId;
        
        setTitle("MotorPH Employee Dashboard - Welcome " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Tab 1: Personal Information
        tabbedPane.addTab("Personal Info", createPersonalInfoPanel());
        
        // Tab 2: Salary Information
        tabbedPane.addTab("Salary Info", createSalaryInfoPanel());
        
        // Tab 3: File Leave
        tabbedPane.addTab("File Leave", createLeavePanel());
        
        // Tab 4: View Payslip
        tabbedPane.addTab("Payslip", createPayslipPanel());
        
        add(tabbedPane);
        
        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(e -> {
            dispose();
            new LoginGUI().setVisible(true);
        });
        fileMenu.add(logoutItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }
    
    private JPanel createPersonalInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Find employee data
        Employee employee = findEmployeeById(userEmployeeId);
        
        if (employee != null) {
            addLabelAndField(panel, gbc, "Employee ID:", employee.getEmployeeId(), 0);
            addLabelAndField(panel, gbc, "Name:", employee.getFirstName() + " " + 
                           employee.getMiddleName() + " " + employee.getLastName(), 1);
            addLabelAndField(panel, gbc, "Position:", employee.getPosition(), 2);
            addLabelAndField(panel, gbc, "Department:", employee.getDepartment(), 3);
            addLabelAndField(panel, gbc, "Basic Salary:", String.format("₱%,.2f", employee.getBasicSalary()), 4);
            addLabelAndField(panel, gbc, "Hourly Rate:", String.format("₱%,.2f", employee.getHourlyRate()), 5);
            addLabelAndField(panel, gbc, "Email:", employee.getEmail(), 6);
            addLabelAndField(panel, gbc, "Phone:", employee.getPhone(), 7);
        } else {
            JLabel errorLabel = new JLabel("Employee data not found!");
            errorLabel.setForeground(Color.RED);
            panel.add(errorLabel);
        }
        
        return panel;
    }
    
    private void addLabelAndField(JPanel panel, GridBagConstraints gbc, 
                                 String label, String value, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel(label, JLabel.RIGHT), gbc);
        
        JTextField field = new JTextField(value, 30);
        field.setEditable(false);
        field.setBackground(Color.LIGHT_GRAY);
        gbc.gridx = 1;
        panel.add(field, gbc);
    }
    
    private Employee findEmployeeById(String employeeId) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("employees.csv"));
            String line;
            boolean isHeader = true;
            
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                
                String[] data = line.split(",");
                if (data.length >= 1 && data[0].trim().equals(employeeId)) {
                    return new Employee(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        data[3].trim(),
                        data[4].trim(),
                        data[5].trim(),
                        Double.parseDouble(data[6].trim()),
                        Double.parseDouble(data[7].trim()),
                        data[8].trim(),
                        data[9].trim()
                    );
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    private JPanel createSalaryInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Sample salary calculation
        Employee employee = findEmployeeById(userEmployeeId);
        if (employee != null) {
            double basicSalary = employee.getBasicSalary();
            double hourlyRate = employee.getHourlyRate();
            double hoursWorked = 160; // Sample: 160 hours/month
            
            double grossSalary = hourlyRate * hoursWorked;
            double sssDeduction = grossSalary * 0.045; // 4.5%
            double philhealthDeduction = grossSalary * 0.0275; // 2.75%
            double tax = grossSalary * 0.15; // 15%
            double netSalary = grossSalary - sssDeduction - philhealthDeduction - tax;
            
            panel.add(new JLabel("Basic Salary:"));
            panel.add(new JLabel(String.format("₱%,.2f", basicSalary)));
            
            panel.add(new JLabel("Hours Worked:"));
            panel.add(new JLabel(String.format("%.2f hours", hoursWorked)));
            
            panel.add(new JLabel("Gross Salary:"));
            panel.add(new JLabel(String.format("₱%,.2f", grossSalary)));
            
            panel.add(new JLabel("Total Deductions:"));
            panel.add(new JLabel(String.format("₱%,.2f", (sssDeduction + philhealthDeduction + tax))));
            
            panel.add(new JLabel("NET SALARY:"));
            JLabel netLabel = new JLabel(String.format("₱%,.2f", netSalary));
            netLabel.setFont(new Font("Arial", Font.BOLD, 16));
            netLabel.setForeground(new Color(0, 128, 0));
            panel.add(netLabel);
        }
        
        return panel;
    }
    
    private JPanel createLeavePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Leave Type:"), gbc);
        
        String[] leaveTypes = {"Vacation", "Sick", "Emergency", "Maternity", "Paternity"};
        JComboBox<String> leaveTypeCombo = new JComboBox<>(leaveTypes);
        gbc.gridx = 1;
        panel.add(leaveTypeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Start Date (YYYY-MM-DD):"), gbc);
        
        JTextField startDateField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(startDateField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("End Date (YYYY-MM-DD):"), gbc);
        
        JTextField endDateField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(endDateField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Reason:"), gbc);
        
        JTextArea reasonArea = new JTextArea(3, 20);
        JScrollPane scrollPane = new JScrollPane(reasonArea);
        gbc.gridx = 1;
        panel.add(scrollPane, gbc);
        
        JButton submitButton = new JButton("Submit Leave Request");
        submitButton.setBackground(new Color(52, 152, 219));
        submitButton.setForeground(Color.WHITE);
        
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(submitButton, gbc);
        
        submitButton.addActionListener(e -> {
            if (startDateField.getText().isEmpty() || endDateField.getText().isEmpty() || 
                reasonArea.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Save leave request to CSV
            saveLeaveRequest(leaveTypeCombo.getSelectedItem().toString(), 
                           startDateField.getText(), endDateField.getText(), 
                           reasonArea.getText());
            
            JOptionPane.showMessageDialog(this, "Leave request submitted successfully!", 
                                        "Success", JOptionPane.INFORMATION_MESSAGE);
            
            // Clear fields
            startDateField.setText("");
            endDateField.setText("");
            reasonArea.setText("");
        });
        
        return panel;
    }
    
    private void saveLeaveRequest(String type, String startDate, String endDate, String reason) {
        try {
            FileWriter writer = new FileWriter("leave_requests.csv", true); // Append mode
            String record = String.format("%s,%s,%s,%s,%s,%s,%s\n",
                userEmployeeId,
                currentUser,
                type,
                startDate,
                endDate,
                new java.util.Date(),
                reason);
            writer.write(record);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private JPanel createPayslipPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JTextArea payslipArea = new JTextArea(20, 50);
        payslipArea.setEditable(false);
        payslipArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(payslipArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JButton generateButton = new JButton("Generate Payslip");
        generateButton.addActionListener(e -> generatePayslip(payslipArea));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(generateButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private void generatePayslip(JTextArea payslipArea) {
        Employee employee = findEmployeeById(userEmployeeId);
        if (employee != null) {
            StringBuilder payslip = new StringBuilder();
            payslip.append("===============================================\n");
            payslip.append("                MOTORPH PAYSLIP               \n");
            payslip.append("===============================================\n");
            payslip.append(String.format("Employee ID: %-30s\n", employee.getEmployeeId()));
            payslip.append(String.format("Employee Name: %-28s\n", 
                employee.getFirstName() + " " + employee.getLastName()));
            payslip.append(String.format("Position: %-33s\n", employee.getPosition()));
            payslip.append(String.format("Department: %-31s\n", employee.getDepartment()));
            payslip.append(String.format("Pay Period: %-30s\n", 
                new SimpleDateFormat("MMMM yyyy").format(new Date())));
            payslip.append("-----------------------------------------------\n");
            
            // Earnings
            payslip.append("EARNINGS:\n");
            double hoursWorked = 160;
            double regularPay = employee.getHourlyRate() * hoursWorked;
            double overtimePay = 5000.00; // Sample overtime
            payslip.append(String.format("  Regular Pay (%.2f hours): %,15.2f\n", hoursWorked, regularPay));
            payslip.append(String.format("  Overtime Pay: %,24.2f\n", overtimePay));
            double grossPay = regularPay + overtimePay;
            payslip.append(String.format("  Gross Pay: %,27.2f\n", grossPay));
            
            // Deductions
            payslip.append("DEDUCTIONS:\n");
            double sss = grossPay * 0.045;
            double philhealth = grossPay * 0.0275;
            double tax = grossPay * 0.15;
            payslip.append(String.format("  SSS: %,34.2f\n", sss));
            payslip.append(String.format("  PhilHealth: %,29.2f\n", philhealth));
            payslip.append(String.format("  Withholding Tax: %,23.2f\n", tax));
            double totalDeductions = sss + philhealth + tax;
            payslip.append(String.format("  Total Deductions: %,22.2f\n", totalDeductions));
            
            // Net Pay
            payslip.append("-----------------------------------------------\n");
            double netPay = grossPay - totalDeductions;
            payslip.append(String.format("NET PAY: %,32.2f\n", netPay));
            payslip.append("===============================================\n");
            payslip.append("Generated on: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            
            payslipArea.setText(payslip.toString());
        }
    }
}

