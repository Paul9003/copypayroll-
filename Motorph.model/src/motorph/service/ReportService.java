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
import motorph.data.EmployeeDAO;
import motorph.data.CSVFileHandler;

import java.util.List;
import java.util.ArrayList;
import java.util.Date;

public class ReportService {
    private EmployeeDAO employeeDAO;
    private CSVFileHandler csvHandler;
    
    public ReportService() {
        this.employeeDAO = new EmployeeDAO();
        this.csvHandler = new CSVFileHandler();
    }
    
    public List<Payslip> generatePayrollReport(Date startDate, Date endDate) {
        // This would normally query payslips from database
        // For now, return empty list
        System.out.println("Generating payroll report from " + startDate + " to " + endDate);
        return new ArrayList<>();
    }
    
    public String generateEmployeeSummary() {
        List<Employee> employees = employeeDAO.getAllEmployees();
        
        StringBuilder report = new StringBuilder();
        report.append("\n=== EMPLOYEE SUMMARY REPORT ===\n");
        report.append(String.format("%-10s %-20s %-15s %-15s %-10s\n", 
                      "ID", "Name", "Position", "Department", "Leave Credits"));
        report.append("--------------------------------------------------------\n");
        
        for(Employee emp : employees) {
            report.append(String.format("%-10d %-20s %-15s %-15s %-10d\n",
                          emp.getEmployeeId(),
                          emp.getFullName(),
                          emp.getPosition(),
                          emp.getDepartment(),
                          emp.getLeaveCredits()));
        }
        
        report.append("Total Employees: " + employees.size() + "\n");
        return report.toString();
    }
    
    public boolean exportToCSV(String filename, List<String[]> data) {
        return csvHandler.writeCSV(filename, data);
    }
    
    public String generateDepartmentReport(String department) {
        List<Employee> employees = employeeDAO.getEmployeesByDepartment(department);
        
        StringBuilder report = new StringBuilder();
        report.append("\n=== DEPARTMENT REPORT: " + department + " ===\n");
        report.append(String.format("%-10s %-20s %-15s %-10s\n", 
                      "ID", "Name", "Position", "Salary"));
        report.append("------------------------------------------------\n");
        
        double totalSalary = 0;
        for(Employee emp : employees) {
            double monthlySalary = emp.getHourlyRate() * 160; // Approx monthly
            report.append(String.format("%-10d %-20s %-15s %-10.2f\n",
                          emp.getEmployeeId(),
                          emp.getFullName(),
                          emp.getPosition(),
                          monthlySalary));
            totalSalary += monthlySalary;
        }
        
        report.append("------------------------------------------------\n");
        report.append(String.format("Total Employees: %d\n", employees.size()));
        report.append(String.format("Total Monthly Salary: %.2f\n", totalSalary));
        report.append(String.format("Average Salary: %.2f\n", 
                      employees.size() > 0 ? totalSalary / employees.size() : 0));
        
        return report.toString();
    }
}

