/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.service;

/**
 *
 * @author Mark Goyon
 */

import motorph.model.Employee;
import motorph.model.Payslip;

public abstract class PayrollCalculator {
    
    // Abstract method - to be implemented by subclasses
    public abstract double calculateNetPay(Employee employee, double hoursWorked);
    
    // Concrete method - common for all calculators
    public Payslip generatePayslip(int payslipId, Employee employee, 
                                   double hoursWorked, java.util.Date start, 
                                   java.util.Date end) {
        
        Payslip payslip = new Payslip(payslipId, employee, start, end, hoursWorked);
        
        // Calculate gross pay
        double grossPay = employee.calculateGrossPay(hoursWorked);
        payslip.setGrossPay(grossPay);
        
        // Calculate deductions and net pay
        payslip.computeDeductions();
        
        // Mark as generated
        payslip.setStatus("GENERATED");
        
        return payslip;
    }
    
    // Protected helper methods
    protected double calculateOvertime(double hoursWorked, double hourlyRate) {
        double overtimeHours = Math.max(hoursWorked - 40, 0);
        return overtimeHours * hourlyRate * 1.5;
    }
    
    protected double calculateNightDifferential(double hoursWorked, double hourlyRate) {
        // Assume 10% night differential for hours between 10pm-6am
        // Simplified - just return 0 for now
        return 0;
    }
}
