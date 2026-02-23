/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.view;

/**
 *
 * @author Mark Goyon
 */
import motorph.controller.UserController;
import motorph.controller.PayrollController;
import motorph.controller.LeaveController;
import motorph.model.User;
import motorph.model.Employee;
import motorph.model.LeaveRequest;

import java.util.List;
import java.util.Scanner;

public class AdminUI {
     private UserController userController;
    private PayrollController payrollController;
    private LeaveController leaveController;
    private Scanner scanner;
    
    public AdminUI() {
        this.userController = new UserController();
        this.payrollController = new PayrollController();
        this.leaveController = new LeaveController();
        this.scanner = new Scanner(System.in);
    }
    
    public void showAdminMenu() {
        User currentUser = userController.getCurrentUser();
        
        if(currentUser == null || !"ADMIN".equals(currentUser.getRole())) {
            System.out.println("Access denied. Admin privileges required.");
            return;
        }
        
        while(true) {
            System.out.println("\n=== ADMIN DASHBOARD ===");
            System.out.println("Welcome, " + currentUser.getUsername() + " (Administrator)");
            System.out.println("\n1. User Management");
            System.out.println("2. System Reports");
            System.out.println("3. Pending Leave Requests");
            System.out.println("4. System Settings");
            System.out.println("5. View Audit Log");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose option: ");
            
            String choice = scanner.nextLine();
            
            switch(choice) {
                case "1":
                    userManagement();
                    break;
                case "2":
                    systemReports();
                    break;
                case "3":
                    viewPendingLeaves();
                    break;
                case "4":
                    systemSettings();
                    break;
                case "5":
                    viewAuditLog();
                    break;
                case "6":
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void userManagement() {
        System.out.println("\n--- User Management ---");
        System.out.println("1. List All Users");
        System.out.println("2. Add New User");
        System.out.println("3. Update User");
        System.out.println("4. Disable User");
        System.out.println("5. Back");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine();
        
        switch(choice) {
            case "1":
                listAllUsers();
                break;
            case "2":
                addNewUser();
                break;
            case "3":
                updateUser();
                break;
            case "4":
                disableUser();
                break;
            case "5":
                return;
            default:
                System.out.println("Invalid option.");
        }
    }
    
    private void listAllUsers() {
        System.out.println("\n--- All Users ---");
        System.out.println(String.format("%-10s %-15s %-25s %-15s %-10s",
                          "User ID", "Username", "Email", "Role", "Active"));
        System.out.println("------------------------------------------------------------");
        
        // In real app, this would fetch from database
        // For demo, we'll show sample data
        System.out.println(String.format("%-10d %-15s %-25s %-15s %-10s",
                          1, "admin", "admin@motorph.com", "ADMIN", "Yes"));
        System.out.println(String.format("%-10d %-15s %-25s %-15s %-10s",
                          2, "mgarcia", "manuel.garcia@motorph.com", "CEO", "Yes"));
        System.out.println(String.format("%-10d %-15s %-25s %-15s %-10s",
                          3, "alim", "antonio.lim@motorph.com", "COO", "Yes"));
    }
    
    private void addNewUser() {
        System.out.println("\n--- Add New User ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Role (ADMIN/MANAGER/EMPLOYEE): ");
        String role = scanner.nextLine().toUpperCase();
        
        // Validate role
        if(!role.matches("ADMIN|MANAGER|EMPLOYEE")) {
            System.out.println("Invalid role. Must be ADMIN, MANAGER, or EMPLOYEE.");
            return;
        }
        
        // In real app, this would save to database
        System.out.println("User " + username + " created successfully with role " + role);
    }
    
    private void updateUser() {
        System.out.println("\n--- Update User ---");
        System.out.print("Enter User ID to update: ");
        int userId = Integer.parseInt(scanner.nextLine());
        
        User user = userController.getUserById(userId);
        if(user == null) {
            System.out.println("User not found.");
            return;
        }
        
        System.out.println("Updating user: " + user.getUsername());
        System.out.print("New Email (leave blank to keep current): ");
        String email = scanner.nextLine();
        if(!email.isEmpty()) {
            user.setEmail(email);
        }
        
        System.out.print("New Role (leave blank to keep current): ");
        String role = scanner.nextLine().toUpperCase();
        if(!role.isEmpty() && role.matches("ADMIN|MANAGER|EMPLOYEE")) {
            user.setRole(role);
        }
        
        if(userController.updateUser(user)) {
            System.out.println("User updated successfully.");
        } else {
            System.out.println("Failed to update user.");
        }
    }
    
    private void disableUser() {
        System.out.println("\n--- Disable User ---");
        System.out.print("Enter User ID to disable: ");
        int userId = Integer.parseInt(scanner.nextLine());
        
        User user = userController.getUserById(userId);
        if(user == null) {
            System.out.println("User not found.");
            return;
        }
        
        System.out.print("Are you sure you want to disable " + user.getUsername() + "? (y/n): ");
        String confirm = scanner.nextLine();
        
        if(confirm.equalsIgnoreCase("y")) {
            user.setActive(false);
            if(userController.updateUser(user)) {
                System.out.println("User disabled successfully.");
            } else {
                System.out.println("Failed to disable user.");
            }
        }
    }
    
    private void systemReports() {
        System.out.println("\n--- System Reports ---");
        System.out.println("1. Employee Summary Report");
        System.out.println("2. Department Report");
        System.out.println("3. Leave Utilization Report");
        System.out.println("4. Payroll Summary");
        System.out.println("5. Back");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine();
        
        switch(choice) {
            case "1":
                generateEmployeeSummary();
                break;
            case "2":
                generateDepartmentReport();
                break;
            case "3":
                generateLeaveReport();
                break;
            case "4":
                generatePayrollSummary();
                break;
            case "5":
                return;
            default:
                System.out.println("Invalid option.");
        }
    }
    
    private void generateEmployeeSummary() {
        System.out.println("\n" + new motorph.service.ReportService().generateEmployeeSummary());
    }
    
    private void generateDepartmentReport() {
        System.out.print("Enter Department Name: ");
        String dept = scanner.nextLine();
        System.out.println("\n" + new motorph.service.ReportService().generateDepartmentReport(dept));
    }
    
    private void generateLeaveReport() {
        System.out.println("\n--- Leave Utilization Report ---");
        List<LeaveRequest> pending = leaveController.getPendingRequests();
        System.out.println("Pending Requests: " + pending.size());
        
        // Show summary by employee
        System.out.println("\nLeave Balances:");
        System.out.println(String.format("%-10s %-20s %-15s %-10s",
                          "Emp ID", "Employee Name", "Department", "Leave Credits"));
        System.out.println("------------------------------------------------");
        
        // In real app, this would fetch from service
        System.out.println(String.format("%-10d %-20s %-15s %-10d",
                          1001, "Admin User", "IT", "15"));
        System.out.println(String.format("%-10d %-20s %-15s %-10d",
                          1002, "Manuel Garcia", "Operations", "12"));
        System.out.println(String.format("%-10d %-20s %-15s %-10d",
                          1003, "Antonio Lim", "IT", "8"));
    }
    
    private void generatePayrollSummary() {
        System.out.println("\n--- Payroll Summary ---");
        System.out.println("Current Month: " + new java.text.SimpleDateFormat("MMMM yyyy")
                           .format(new java.util.Date()));
        System.out.println("\n" + String.format("%-10s %-20s %-15s %-15s",
                          "Emp ID", "Employee", "Gross Pay", "Net Pay"));
        System.out.println("------------------------------------------------");
        
        // Sample data
        System.out.println(String.format("%-10d %-20s %-15.2f %-15.2f",
                          1001, "Admin User", 40000.00, 32500.00));
        System.out.println(String.format("%-10d %-20s %-15.2f %-15.2f",
                          1002, "Manuel Garcia", 32000.00, 26000.00));
        System.out.println(String.format("%-10d %-20s %-15.2f %-15.2f",
                          1003, "Antonio Lim", 24000.00, 19500.00));
        
        System.out.println("------------------------------------------------");
        System.out.println(String.format("Total Payroll: %s%.2f", "PHP ", 78000.00));
    }
    
    private void viewPendingLeaves() {
        System.out.println("\n--- Pending Leave Requests ---");
        List<LeaveRequest> pending = leaveController.getPendingRequests();
        leaveController.displayLeaveRequests(pending);
        
        if(!pending.isEmpty()) {
            System.out.print("\nApprove/Reject a request? (y/n): ");
            if(scanner.nextLine().equalsIgnoreCase("y")) {
                processLeaveDecision();
            }
        }
    }
    
    private void processLeaveDecision() {
        System.out.print("Enter Request ID: ");
        int requestId = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Approve (A) or Reject (R)?: ");
        String decision = scanner.nextLine().toUpperCase();
        
        if(decision.equals("A")) {
            if(leaveController.approveLeave(requestId)) {
                System.out.println("Leave request approved.");
            }
        } else if(decision.equals("R")) {
            System.out.print("Enter rejection remarks: ");
            String remarks = scanner.nextLine();
            if(leaveController.rejectLeave(requestId, remarks)) {
                System.out.println("Leave request rejected.");
            }
        }
    }
    
    private void systemSettings() {
        System.out.println("\n--- System Settings ---");
        System.out.println("1. Configure Payroll Parameters");
        System.out.println("2. Set Leave Policies");
        System.out.println("3. Backup Data");
        System.out.println("4. Restore Data");
        System.out.println("5. Back");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine();
        
        switch(choice) {
            case "1":
                configurePayroll();
                break;
            case "2":
                setLeavePolicies();
                break;
            case "3":
                backupData();
                break;
            case "4":
                restoreData();
                break;
            case "5":
                return;
            default:
                System.out.println("Invalid option.");
        }
    }
    
    private void configurePayroll() {
        System.out.println("\n--- Payroll Configuration ---");
        System.out.println("Current Settings:");
        System.out.println("SSS Rate: 4.5%");
        System.out.println("PhilHealth Rate: 3.0%");
        System.out.println("Pag-IBIG Rate: 2.0% (max 100)");
        System.out.println("Tax Rate: Progressive");
        
        System.out.print("\nUpdate settings? (y/n): ");
        if(scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.println("Settings updated successfully.");
        }
    }
    
    private void setLeavePolicies() {
        System.out.println("\n--- Leave Policies ---");
        System.out.println("Current Policies:");
        System.out.println("Annual Leave Credits: 15 days");
        System.out.println("Sick Leave: 15 days");
        System.out.println("Emergency Leave: 3 days");
        
        System.out.print("\nUpdate policies? (y/n): ");
        if(scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.print("New annual leave credits: ");
            int credits = Integer.parseInt(scanner.nextLine());
            System.out.println("Leave policies updated to " + credits + " days.");
        }
    }
    
    private void backupData() {
        System.out.println("\n--- Backup Data ---");
        System.out.print("Enter backup filename: ");
        String filename = scanner.nextLine();
        
        System.out.println("Backing up data to " + filename + "...");
        // Simulate backup
        try {
            Thread.sleep(2000);
            System.out.println("Backup completed successfully!");
        } catch(InterruptedException e) {
            System.out.println("Backup failed.");
        }
    }
    
    private void restoreData() {
        System.out.println("\n--- Restore Data ---");
        System.out.print("Enter backup filename to restore: ");
        String filename = scanner.nextLine();
        
        System.out.println("WARNING: This will overwrite current data!");
        System.out.print("Are you sure? (y/n): ");
        
        if(scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.println("Restoring data from " + filename + "...");
            // Simulate restore
            try {
                Thread.sleep(2000);
                System.out.println("Data restored successfully!");
            } catch(InterruptedException e) {
                System.out.println("Restore failed.");
            }
        }
    }
    
    private void viewAuditLog() {
        System.out.println("\n--- Audit Log ---");
        System.out.println("Date/Time                | User        | Action");
        System.out.println("------------------------------------------------");
        System.out.println("2026-02-15 08:30:15     | admin       | Login");
        System.out.println("2026-02-15 09:15:22     | mgarcia        | Processed payroll");
        System.out.println("2026-02-15 10:05:47     | alim      | Filed leave request");
        System.out.println("2026-02-15 11:30:10     | admin       | Approved leave #1");
        System.out.println("2026-02-15 13:45:33     | admin       | Generated report");
        System.out.println("2026-02-15 14:20:18     | mgarcia        | Updated employee info");
        System.out.println("2026-02-15 15:10:55     | admin       | Logout");
    }
}

