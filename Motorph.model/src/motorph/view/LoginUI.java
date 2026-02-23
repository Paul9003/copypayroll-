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
import motorph.model.User;
import java.util.Scanner;

public class LoginUI {
     private UserController userController;
    private Scanner scanner;
    
    public LoginUI() {
        this.userController = new UserController();
        this.scanner = new Scanner(System.in);
    }
    
    public User showLoginScreen() {
        System.out.println("\n========================================");
        System.out.println("     MOTORPH PAYROLL SYSTEM v1.0");
        System.out.println("========================================");
        
        while(true) {
            System.out.println("\n1. Standard Login");
            System.out.println("2. Admin Login");
            System.out.println("3. Biometric Login");
            System.out.println("4. Exit");
            System.out.print("Choose login type: ");
            
            String choice = scanner.nextLine();
            
            switch(choice) {
                case "1":
                    User user = standardLogin();
                    if(user != null) return user;
                    break;
                case "2":
                    user = adminLogin();
                    if(user != null) return user;
                    break;
                case "3":
                    user = biometricLogin();
                    if(user != null) return user;
                    break;
                case "4":
                    System.out.println("Thank you for using MotorPH Payroll System. Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private User standardLogin() {
        System.out.println("\n--- Standard Login ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        User user = userController.login(username, password);
        
        if(user != null) {
            System.out.println("Login successful! Welcome " + user.getUsername());
        } else {
            System.out.println("Login failed. Please check your credentials.");
        }
        
        return user;
    }
    
    private User adminLogin() {
        System.out.println("\n--- Admin Login ---");
        System.out.print("Admin Username: ");
        String username = scanner.nextLine();
        System.out.print("Admin Password: ");
        String password = scanner.nextLine();
        System.out.print("Security Key: ");
        String securityKey = scanner.nextLine();
        
        // For demo purposes, accept any security key for admin
        if(!"MOTORPH2024".equals(securityKey)) {
            System.out.println("Invalid security key.");
            return null;
        }
        
        User user = userController.login(username, password, "ADMIN");
        
        if(user != null && "ADMIN".equals(user.getRole())) {
            System.out.println("Admin login successful!");
        } else if(user != null) {
            System.out.println("User is not an admin. Access denied.");
            return null;
        }
        
        return user;
    }
    
    private User biometricLogin() {
        System.out.println("\n--- Biometric Login ---");
        System.out.print("Employee ID: ");
        String empId = scanner.nextLine();
        System.out.print("Place finger on scanner (Press Enter to simulate)...");
        scanner.nextLine();
        
        // Simulate biometric verification - map employee ID to username
        String username = "";
        switch(empId) {
            case "1001": username = "admin"; break;
            case "1002": username = "mgarcia"; break;
            case "1003": username = "alim"; break;
            default: username = empId;
        }
        
        User user = userController.login(username, "biometric_verified", "BIOMETRIC");
        
        if(user != null) {
            System.out.println("Biometric verification successful!");
        } else {
            System.out.println("Biometric verification failed.");
        }
        
        return user;
    }
    
    public void logout() {
        userController.logout();
        System.out.println("You have been logged out successfully.");
    }
}
