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

public class RegularPayroll extends PayrollCalculator {
    
    private static final double TAX_RATE = 0.15;
    private static final double SSS_RATE = 0.045;
    private static final double PHILHEALTH_RATE = 0.03;
    private static final double PAGIBIG_RATE = 0.02;
    
    @Override
    public double calculateNetPay(Employee employee, double hoursWorked) {
        double grossPay = employee.calculateGrossPay(hoursWorked);
        
        // Compute deductions
        double sss = grossPay * SSS_RATE;
        double philhealth = grossPay * PHILHEALTH_RATE;
        double pagibig = Math.min(grossPay * PAGIBIG_RATE, 100);
        double tax = grossPay * TAX_RATE;
        
        double totalDeductions = sss + philhealth + pagibig + tax;
        
        return grossPay - totalDeductions;
    }
}
 

