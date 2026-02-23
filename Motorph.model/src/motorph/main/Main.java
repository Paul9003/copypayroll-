/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.main;

/**
 *
 * @author Mark Goyon
 */
import motorph.view.LoginUI;
import motorph.view.PayrollUI;
import motorph.view.AdminUI;
import motorph.controller.LeaveController;
import motorph.model.User;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LoginUI loginUI = new LoginUI();
        PayrollUI payrollUI = new PayrollUI();
        AdminUI adminUI = new AdminUI();
        LeaveController leaveController = new LeaveController();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Welcome to MotorPH Payroll System");
        System.out.println("==================================");
        
        while(true) {
            // Login
            User currentUser = loginUI.showLoginScreen();
            
            if(currentUser == null) {
                continue;
            }
            
            // Main menu loop
            boolean loggedIn = true;
            while(loggedIn) {
                System.out.println("\n=== MAIN MENU ===");
                System.out.println("Logged in as: " + currentUser.getUsername() + 
                                 " (" + currentUser.getRole() + ")");
                System.out.println("\n1. Payroll Management");
                System.out.println("2. Leave Management");
                System.out.println("3. Admin Dashboard");
                System.out.println("4. Logout");
                System.out.println("5. Exit System");
                System.out.print("Choose option: ");
                
                String choice = scanner.nextLine();
                
                switch(choice) {
                    case "1":
                        if(currentUser.hasPermission("VIEW_PAYSLIP")) {
                            payrollUI.showPayrollMenu();
                        } else {
                            System.out.println("Access denied. Insufficient permissions.");
                        }
                        break;
                        
                    case "2":
                        if(currentUser.hasPermission("FILE_LEAVE")) {
                            showLeaveMenu(leaveController, currentUser, scanner);
                        } else {
                            System.out.println("Access denied. Insufficient permissions.");
                        }
                        break;
                        
                    case "3":
                        if("ADMIN".equals(currentUser.getRole())) {
                            adminUI.showAdminMenu();
                        } else {
                            System.out.println("Access denied. Admin privileges required.");
                        }
                        break;
                        
                    case "4":
                        loginUI.logout();
                        loggedIn = false;
                        break;
                        
                    case "5":
                        System.out.println("Thank you for using MotorPH Payroll System. Goodbye!");
                        System.exit(0);
                        break;
                        
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
        }
    }
    
    private static void showLeaveMenu(LeaveController leaveController, User user, Scanner scanner) {
        while(true) {
            System.out.println("\n=== LEAVE MANAGEMENT ===");
            System.out.println("1. File Leave Request");
            System.out.println("2. View My Leave Requests");
            System.out.println("3. Check Leave Balance");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose option: ");
            
            String choice = scanner.nextLine();
            
            switch(choice) {
                case "1":
                    fileLeaveRequest(leaveController, user, scanner);
                    break;
                case "2":
                    viewMyLeaveRequests(leaveController, user, scanner);
                    break;
                case "3":
                    checkLeaveBalance(leaveController, user, scanner);
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
    
    private static void fileLeaveRequest(LeaveController leaveController, User user, Scanner scanner) {
        System.out.println("\n--- File Leave Request ---");
        
        try {
            // Get employee ID from user (in real app, this would be linked)
            System.out.print("Employee ID: ");
            int empId = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Start Date (yyyy-MM-dd): ");
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
            java.util.Date startDate = sdf.parse(scanner.nextLine());
            
            System.out.print("End Date (yyyy-MM-dd): ");
            java.util.Date endDate = sdf.parse(scanner.nextLine());
            
            System.out.print("Leave Type (VACATION/SICK/EMERGENCY): ");
            String leaveType = scanner.nextLine().toUpperCase();
            
            System.out.print("Reason: ");
            String reason = scanner.nextLine();
            
            leaveController.fileLeave(empId, startDate, endDate, leaveType, reason);
            
        } catch(Exception e) {
            System.out.println("Error filing leave: " + e.getMessage());
        }
    }
    
    private static void viewMyLeaveRequests(LeaveController leaveController, User user, Scanner scanner) {
        System.out.print("Enter Employee ID: ");
        int empId = Integer.parseInt(scanner.nextLine());
        
        java.util.List<LeaveRequest> requests = leaveController.getEmployeeRequests(empId);
        leaveController.displayLeaveRequests(requests);
    }
    
    private static void checkLeaveBalance(LeaveController leaveController, User user, Scanner scanner) {
        System.out.print("Enter Employee ID: ");
        int empId = Integer.parseInt(scanner.nextLine());
        
        int balance = leaveController.checkLeaveBalance(empId);
        if(balance >= 0) {
            System.out.println("Current leave balance: " + balance + " days");
        } else {
            System.out.println("Employee not found.");
        }
    }
}
