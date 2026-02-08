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
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class HRDashboard extends JFrame {
    private JTable employeeTable;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton, refreshButton;
    private JTextField searchField;
    private String currentUser;
    private String userRole;
    private String userEmployeeId;
    
    public HRDashboard(String username, String role, String employeeId) {
        this.currentUser = username;
        this.userRole = role;
        this.userEmployeeId = employeeId;
        
        setTitle("MotorPH HR Dashboard - Welcome " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        // Create menu bar
        createMenuBar();
        
        // Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create top panel with buttons and search
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addButton = new JButton("Add Employee");
        editButton = new JButton("Edit Employee");
        deleteButton = new JButton("Delete Employee");
        refreshButton = new JButton("Refresh");
        
        // Set button colors
        addButton.setBackground(new Color(46, 204, 113));
        addButton.setForeground(Color.WHITE);
        editButton.setBackground(new Color(52, 152, 219));
        editButton.setForeground(Color.WHITE);
        deleteButton.setBackground(new Color(231, 76, 60));
        deleteButton.setForeground(Color.WHITE);
        refreshButton.setBackground(new Color(149, 165, 166));
        refreshButton.setForeground(Color.WHITE);
        
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);
        
        topPanel.add(buttonPanel, BorderLayout.WEST);
        
        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("Search:"));
        searchField = new JTextField(20);
        searchPanel.add(searchField);
        JButton searchButton = new JButton("Search");
        searchButton.setBackground(new Color(52, 73, 94));
        searchButton.setForeground(Color.WHITE);
        searchPanel.add(searchButton);
        
        topPanel.add(searchPanel, BorderLayout.EAST);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        
        // Create table
        String[] columns = {"Employee ID", "Last Name", "First Name", "Middle Name", 
                          "Position", "Department", "Basic Salary", "Hourly Rate", 
                          "Email", "Phone"};
        
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table non-editable
            }
        };
        
        employeeTable = new JTable(tableModel);
        employeeTable.setRowHeight(25);
        employeeTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        // Add selection listener
        employeeTable.getSelectionModel().addListSelectionListener(e -> {
            boolean rowSelected = employeeTable.getSelectedRow() != -1;
            editButton.setEnabled(rowSelected);
            deleteButton.setEnabled(rowSelected);
        });
        
        JScrollPane scrollPane = new JScrollPane(employeeTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Status bar
        JPanel statusPanel = new JPanel(new BorderLayout());
        JLabel statusLabel = new JLabel("Total Employees: 0");
        statusPanel.add(statusLabel, BorderLayout.WEST);
        JLabel userLabel = new JLabel("Logged in as: " + username + " (" + role + ")");
        statusPanel.add(userLabel, BorderLayout.EAST);
        statusPanel.setBorder(BorderFactory.createEtchedBorder());
        mainPanel.add(statusPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Load data
        loadEmployeeData();
        updateStatusLabel(statusLabel);
        
        // Add button listeners
        addButton.addActionListener(e -> addEmployee());
        editButton.addActionListener(e -> editEmployee());
        deleteButton.addActionListener(e -> deleteEmployee());
        refreshButton.addActionListener(e -> {
            loadEmployeeData();
            updateStatusLabel(statusLabel);
        });
        searchButton.addActionListener(e -> searchEmployees());
        
        // Add window listener to save on close
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveEmployeeData();
            }
        });
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exportItem = new JMenuItem("Export to CSV");
        JMenuItem logoutItem = new JMenuItem("Logout");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        exportItem.addActionListener(e -> exportToCSV());
        logoutItem.addActionListener(e -> logout());
        exitItem.addActionListener(e -> System.exit(0));
        
        fileMenu.add(exportItem);
        fileMenu.addSeparator();
        fileMenu.add(logoutItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        // Reports menu
        JMenu reportsMenu = new JMenu("Reports");
        JMenuItem salaryReportItem = new JMenuItem("Salary Report");
        JMenuItem departmentReportItem = new JMenuItem("Department Report");
        
        reportsMenu.add(salaryReportItem);
        reportsMenu.add(departmentReportItem);
        
        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        
        helpMenu.add(aboutItem);
        
        menuBar.add(fileMenu);
        menuBar.add(reportsMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void loadEmployeeData() {
        tableModel.setRowCount(0); // Clear existing data
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader("employees.csv"));
            String line;
            boolean isHeader = true;
            
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue; // Skip header
                }
                
                String[] data = line.split(",");
                if (data.length >= 10) {
                    tableModel.addRow(data);
                }
            }
            reader.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading employee data: " + e.getMessage(),
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void saveEmployeeData() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("employees.csv"));
            // Write header
            writer.println("employeeId,lastName,firstName,middleName,position,department,basicSalary,hourlyRate,email,phone");
            
            // Write all rows
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                StringBuilder row = new StringBuilder();
                for (int j = 0; j < tableModel.getColumnCount(); j++) {
                    Object value = tableModel.getValueAt(i, j);
                    row.append(value != null ? value.toString() : "");
                    if (j < tableModel.getColumnCount() - 1) {
                        row.append(",");
                    }
                }
                writer.println(row.toString());
            }
            writer.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving employee data: " + e.getMessage(),
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addEmployee() {
        EmployeeDialog dialog = new EmployeeDialog(this, "Add New Employee", null);
        dialog.setVisible(true);
        
        if (dialog.isSaved()) {
            Employee newEmployee = dialog.getEmployee();
            tableModel.addRow(new Object[]{
                newEmployee.getEmployeeId(),
                newEmployee.getLastName(),
                newEmployee.getFirstName(),
                newEmployee.getMiddleName(),
                newEmployee.getPosition(),
                newEmployee.getDepartment(),
                newEmployee.getBasicSalary(),
                newEmployee.getHourlyRate(),
                newEmployee.getEmail(),
                newEmployee.getPhone()
            });
            saveEmployeeData();
            
            // Also add to users.csv
            addUserToCSV(newEmployee.getEmployeeId(), newEmployee.getFirstName().toLowerCase() + "123", 
                        "Employee", newEmployee.getEmployeeId());
        }
    }
    
    private void editEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow >= 0) {
            String employeeId = tableModel.getValueAt(selectedRow, 0).toString();
            String lastName = tableModel.getValueAt(selectedRow, 1).toString();
            String firstName = tableModel.getValueAt(selectedRow, 2).toString();
            String middleName = tableModel.getValueAt(selectedRow, 3).toString();
            String position = tableModel.getValueAt(selectedRow, 4).toString();
            String department = tableModel.getValueAt(selectedRow, 5).toString();
            double basicSalary = Double.parseDouble(tableModel.getValueAt(selectedRow, 6).toString());
            double hourlyRate = Double.parseDouble(tableModel.getValueAt(selectedRow, 7).toString());
            String email = tableModel.getValueAt(selectedRow, 8).toString();
            String phone = tableModel.getValueAt(selectedRow, 9).toString();
            
            Employee currentEmployee = new Employee(employeeId, lastName, firstName, middleName,
                                                   position, department, basicSalary, hourlyRate,
                                                   email, phone);
            
            EmployeeDialog dialog = new EmployeeDialog(this, "Edit Employee", currentEmployee);
            dialog.setVisible(true);
            
            if (dialog.isSaved()) {
                Employee updatedEmployee = dialog.getEmployee();
                tableModel.setValueAt(updatedEmployee.getEmployeeId(), selectedRow, 0);
                tableModel.setValueAt(updatedEmployee.getLastName(), selectedRow, 1);
                tableModel.setValueAt(updatedEmployee.getFirstName(), selectedRow, 2);
                tableModel.setValueAt(updatedEmployee.getMiddleName(), selectedRow, 3);
                tableModel.setValueAt(updatedEmployee.getPosition(), selectedRow, 4);
                tableModel.setValueAt(updatedEmployee.getDepartment(), selectedRow, 5);
                tableModel.setValueAt(updatedEmployee.getBasicSalary(), selectedRow, 6);
                tableModel.setValueAt(updatedEmployee.getHourlyRate(), selectedRow, 7);
                tableModel.setValueAt(updatedEmployee.getEmail(), selectedRow, 8);
                tableModel.setValueAt(updatedEmployee.getPhone(), selectedRow, 9);
                
                saveEmployeeData();
            }
        }
    }
    
    private void deleteEmployee() {
        int selectedRow = employeeTable.getSelectedRow();
        if (selectedRow >= 0) {
            String employeeId = tableModel.getValueAt(selectedRow, 0).toString();
            String employeeName = tableModel.getValueAt(selectedRow, 2).toString() + " " + 
                                 tableModel.getValueAt(selectedRow, 1).toString();
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to delete employee: " + employeeName + " (ID: " + employeeId + ")?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                tableModel.removeRow(selectedRow);
                saveEmployeeData();
                
                // Also remove from users.csv
                removeUserFromCSV(employeeId);
                
                JOptionPane.showMessageDialog(this, "Employee deleted successfully!",
                                            "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void searchEmployees() {
        String searchText = searchField.getText().trim().toLowerCase();
        if (searchText.isEmpty()) {
            loadEmployeeData();
            return;
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader("employees.csv"));
            String line;
            boolean isHeader = true;
            tableModel.setRowCount(0); // Clear table
            
            while ((line = reader.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }
                
                if (line.toLowerCase().contains(searchText)) {
                    String[] data = line.split(",");
                    if (data.length >= 10) {
                        tableModel.addRow(data);
                    }
                }
            }
            reader.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error searching employees: " + e.getMessage(),
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void addUserToCSV(String username, String password, String role, String employeeId) {
        try {
            FileWriter writer = new FileWriter("users.csv", true); // Append mode
            writer.write("\n" + username + "," + password + "," + role + "," + employeeId);
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void removeUserFromCSV(String employeeId) {
        try {
            List<String> lines = new ArrayList<>();
            BufferedReader reader = new BufferedReader(new FileReader("users.csv"));
            String line;
            
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4 && !parts[3].trim().equals(employeeId)) {
                    lines.add(line);
                }
            }
            reader.close();
            
            // Rewrite file
            PrintWriter writer = new PrintWriter(new FileWriter("users.csv"));
            for (String l : lines) {
                writer.println(l);
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private void exportToCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Export Employees to CSV");
        fileChooser.setSelectedFile(new File("employees_export_" + 
            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".csv"));
        
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                PrintWriter writer = new PrintWriter(new FileWriter(file));
                
                // Write header
                for (int i = 0; i < tableModel.getColumnCount(); i++) {
                    writer.print(tableModel.getColumnName(i));
                    if (i < tableModel.getColumnCount() - 1) writer.print(",");
                }
                writer.println();
                
                // Write data
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    for (int j = 0; j < tableModel.getColumnCount(); j++) {
                        Object value = tableModel.getValueAt(i, j);
                        writer.print(value != null ? value.toString() : "");
                        if (j < tableModel.getColumnCount() - 1) writer.print(",");
                    }
                    writer.println();
                }
                writer.close();
                
                JOptionPane.showMessageDialog(this, "Data exported successfully to: " + file.getAbsolutePath(),
                                            "Export Successful", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error exporting data: " + e.getMessage(),
                                            "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", "Confirm Logout", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            dispose(); // Close current window
            new LoginGUI().setVisible(true); // Show login window
        }
    }
    
    private void updateStatusLabel(JLabel statusLabel) {
        statusLabel.setText("Total Employees: " + (tableModel.getRowCount()));
    }
    
    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
            "MotorPH Payroll System v1.0\n\n" +
            "HR Dashboard Module\n" +
            "Manage employee records, process payroll, and generate reports\n\n" +
            "© 2024 MotorPH Corporation",
            "About MotorPH Payroll System",
            JOptionPane.INFORMATION_MESSAGE);
    }
}
    

