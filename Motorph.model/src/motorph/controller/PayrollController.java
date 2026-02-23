/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.controller;

/**
 *
 * @author Mark Goyon
 */
import motorph.model.Employee;
import motorph.model.Payslip;
import motorph.service.PayrollCalculator;
import motorph.service.RegularPayroll;
import motorph.service.ContractualPayroll;
import motorph.data.EmployeeDAO;

import java.util.Date;
import java.util.List;

public class PayrollController {
    private PayrollCalculator payrollCalculator;
    private EmployeeDAO employeeDAO;
    private int nextPayslipId = 1;
    
    public PayrollController() {
        this.employeeDAO = new EmployeeDAO();
        // Default to regular payroll
        this.payrollCalculator = new RegularPayroll();
    }
    
    public void setPayrollType(String type) {
        if("REGULAR".equalsIgnoreCase(type)) {
            this.payrollCalculator = new RegularPayroll();
        } else if("CONTRACTUAL".equalsIgnoreCase(type)) {
            this.payrollCalculator = new ContractualPayroll();
        }
    }
    
    public Payslip processPayroll(int employeeId, double hoursWorked, 
                                   Date startDate, Date endDate) {
        Employee emp = employeeDAO.findById(employeeId);
        
        if(emp == null) {
            System.out.println("Employee not found with ID: " + employeeId);
            return null;
        }
        
        Payslip payslip = payrollCalculator.generatePayslip(
            nextPayslipId++, emp, hoursWorked, startDate, endDate
        );
        
        System.out.println("Payroll processed successfully for " + emp.getFullName());
        System.out.println("Net Pay: " + payslip.getNetPay());
        
        return payslip;
    }
    
    public void processAllPayroll(double hoursWorked, Date startDate, Date endDate) {
        List<Employee> employees = employeeDAO.getAllEmployees();
        
        System.out.println("\n=== PROCESSING PAYROLL FOR ALL EMPLOYEES ===");
        System.out.println("Period: " + startDate + " to " + endDate);
        System.out.println("----------------------------------------");
        
        double totalPayroll = 0;
        for(Employee emp : employees) {
            Payslip payslip = processPayroll(emp.getEmployeeId(), hoursWorked, startDate, endDate);
            if(payslip != null) {
                totalPayroll += payslip.getNetPay();
                System.out.println(payslip.generatePayslipText());
            }
        }
        
        System.out.println("----------------------------------------");
        System.out.println("TOTAL PAYROLL: " + totalPayroll);
    }
    
    public Payslip viewPayslip(int payslipId) {
        // In real app, this would query from database
        System.out.println("Viewing payslip: " + payslipId);
        return null;
    }
    
    public List<Payslip> getEmployeePayslips(int employeeId) {
        // In real app, this would query from database
        System.out.println("Getting payslips for employee: " + employeeId);
        return null;
    }
}

