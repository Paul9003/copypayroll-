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

public class ContractualPayroll extends PayrollCalculator {
    
    // Contractual employees have different computation
    @Override
    public double calculateNetPay(Employee employee, double hoursWorked) {
        // Contractual: no benefits, just hourly rate with 5% tax
        double grossPay = employee.getHourlyRate() * hoursWorked;
        double tax = grossPay * 0.05;
        
        return grossPay - tax;
    }
} 

