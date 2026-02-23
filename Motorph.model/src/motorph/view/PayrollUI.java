/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.view;

/**
 *
 * @author Mark Goyon
 */
import motorph.controller.PayrollController;
import motorph.controller.UserController;
import motorph.model.Payslip;
import motorph.model.User;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class PayrollUI {
    private PayrollController payrollController;
    private UserController userController;
    private Scanner scanner;
    private SimpleDateFormat dateFormat;
    
    public PayrollUI() {
        this.payrollController = new PayrollController();
        this.userController = new UserController();
        this.scanner = new Scanner(System.in);
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    }
    
    public void showPayrollMenu() {
        while(true) {
            System.out.println("\n=== PAYROLL MENU ===");
            System.out.println("1. Process Individual Payroll");
            System.out.println("2. Process All Payroll");
            System.out.println("3. View Payslip");
            System.out.println("4. Set Payroll Type");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option: ");
            
            String choice = scanner.nextLine();
            
            switch(choice) {
                case "1":
                    processIndividualPayroll();
                    break;
                case "2":
                    processAllPayroll();
                    break;
                case "3":
                    viewPayslip();
                    break;
                case "4":
                    setPayrollType();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void processIndividualPayroll() {
        System.out.println("\n--- Process Individual Payroll ---");
        
        try {
            System.out.print("Employee ID: ");
            int empId = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Hours Worked: ");
            double hoursWorked = Double.parseDouble(scanner.nextLine());
            
            System.out.print("Period Start Date (yyyy-MM-dd): ");
            Date startDate = dateFormat.parse(scanner.nextLine());
            
            System.out.print("Period End Date (yyyy-MM-dd): ");
            Date endDate = dateFormat.parse(scanner.nextLine());
            
            Payslip payslip = payrollController.processPayroll(empId, hoursWorked, 
                                                              startDate, endDate);
            
            if(payslip != null) {
                System.out.println("\n" + payslip.generatePayslipText());
            }
            
        } catch(NumberFormatException e) {
            System.out.println("Invalid number format.");
        } catch(ParseException e) {
            System.out.println("Invalid date format. Use yyyy-MM-dd");
        }
    }
    
    private void processAllPayroll() {
        System.out.println("\n--- Process All Payroll ---");
        
        try {
            System.out.print("Hours Worked (for all employees): ");
            double hoursWorked = Double.parseDouble(scanner.nextLine());
            
            System.out.print("Period Start Date (yyyy-MM-dd): ");
            Date startDate = dateFormat.parse(scanner.nextLine());
            
            System.out.print("Period End Date (yyyy-MM-dd): ");
            Date endDate = dateFormat.parse(scanner.nextLine());
            
            payrollController.processAllPayroll(hoursWorked, startDate, endDate);
            
        } catch(NumberFormatException e) {
            System.out.println("Invalid number format.");
        } catch(ParseException e) {
            System.out.println("Invalid date format. Use yyyy-MM-dd");
        }
    }
    
    private void viewPayslip() {
        System.out.println("\n--- View Payslip ---");
        
        if(!userController.hasPermission("VIEW_PAYSLIP")) {
            System.out.println("You don't have permission to view payslips.");
            return;
        }
        
        try {
            System.out.print("Payslip ID: ");
            int payslipId = Integer.parseInt(scanner.nextLine());
            
            Payslip payslip = payrollController.viewPayslip(payslipId);
            
            if(payslip != null) {
                System.out.println(payslip.generatePayslipText());
            } else {
                System.out.println("Payslip not found.");
            }
            
        } catch(NumberFormatException e) {
            System.out.println("Invalid payslip ID.");
        }
    }
    
    private void setPayrollType() {
        System.out.println("\n--- Set Payroll Type ---");
        System.out.println("1. Regular Payroll");
        System.out.println("2. Contractual Payroll");
        System.out.print("Choose type: ");
        
        String choice = scanner.nextLine();
        
        switch(choice) {
            case "1":
                payrollController.setPayrollType("REGULAR");
                System.out.println("Payroll type set to: Regular");
                break;
            case "2":
                payrollController.setPayrollType("CONTRACTUAL");
                System.out.println("Payroll type set to: Contractual");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}
