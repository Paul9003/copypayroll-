/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.model;

/**
 *
 * @author Mark Goyon
 */

import java.util.Date;
import java.text.NumberFormat;
import java.util.Locale;

public class Payslip {
    // Encapsulated fields
    private int payslipId;
    private Employee employee;
    private Date payPeriodStart;
    private Date payPeriodEnd;
    private Date generatedDate;
    private double hoursWorked;
    private double grossPay;
    private double sssDeduction;
    private double philhealthDeduction;
    private double pagibigDeduction;
    private double taxDeduction;
    private double totalDeductions;
    private double netPay;
    private String status;
    
    // Constructor
    public Payslip(int payslipId, Employee employee, Date payPeriodStart, 
                  Date payPeriodEnd, double hoursWorked) {
        this.payslipId = payslipId;
        this.employee = employee;
        this.payPeriodStart = payPeriodStart;
        this.payPeriodEnd = payPeriodEnd;
        this.hoursWorked = hoursWorked;
        this.generatedDate = new Date();
        this.status = "DRAFT";
    }
    
    // Getters and Setters
    public int getPayslipId() { return payslipId; }
    public void setPayslipId(int payslipId) { this.payslipId = payslipId; }
    
    public Employee getEmployee() { return employee; }
    
    public Date getPayPeriodStart() { return payPeriodStart; }
    public void setPayPeriodStart(Date payPeriodStart) { this.payPeriodStart = payPeriodStart; }
    
    public Date getPayPeriodEnd() { return payPeriodEnd; }
    public void setPayPeriodEnd(Date payPeriodEnd) { this.payPeriodEnd = payPeriodEnd; }
    
    public Date getGeneratedDate() { return generatedDate; }
    
    public double getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(double hoursWorked) { 
        if(hoursWorked >= 0) {
            this.hoursWorked = hoursWorked;
        }
    }
    
    public double getGrossPay() { return grossPay; }
    public void setGrossPay(double grossPay) { this.grossPay = grossPay; }
    
    public double getSssDeduction() { return sssDeduction; }
    public void setSssDeduction(double sssDeduction) { this.sssDeduction = sssDeduction; }
    
    public double getPhilhealthDeduction() { return philhealthDeduction; }
    public void setPhilhealthDeduction(double philhealthDeduction) { this.philhealthDeduction = philhealthDeduction; }
    
    public double getPagibigDeduction() { return pagibigDeduction; }
    public void setPagibigDeduction(double pagibigDeduction) { this.pagibigDeduction = pagibigDeduction; }
    
    public double getTaxDeduction() { return taxDeduction; }
    public void setTaxDeduction(double taxDeduction) { this.taxDeduction = taxDeduction; }
    
    public double getTotalDeductions() { return totalDeductions; }
    public void setTotalDeductions(double totalDeductions) { this.totalDeductions = totalDeductions; }
    
    public double getNetPay() { return netPay; }
    public void setNetPay(double netPay) { this.netPay = netPay; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    // Business methods
    public void computeDeductions() {
        // SSS deduction (simplified)
        this.sssDeduction = calculateSSS(grossPay);
        
        // PhilHealth (simplified)
        this.philhealthDeduction = grossPay * 0.03;
        
        // Pag-IBIG (simplified)
        this.pagibigDeduction = Math.min(grossPay * 0.02, 100);
        
        // Withholding tax (simplified)
        this.taxDeduction = calculateTax(grossPay);
        
        this.totalDeductions = sssDeduction + philhealthDeduction + 
                               pagibigDeduction + taxDeduction;
        this.netPay = grossPay - totalDeductions;
    }
    
    private double calculateSSS(double gross) {
        // Simplified SSS computation
        if(gross <= 10000) return 500;
        if(gross <= 20000) return 1000;
        if(gross <= 30000) return 1500;
        return 2000;
    }
    
    private double calculateTax(double gross) {
        // Simplified tax computation
        if(gross <= 20833) return 0;
        if(gross <= 33333) return (gross - 20833) * 0.15;
        if(gross <= 66667) return 1875 + (gross - 33333) * 0.20;
        if(gross <= 166667) return 8541.80 + (gross - 66667) * 0.25;
        if(gross <= 666667) return 33541.80 + (gross - 166667) * 0.30;
        return 183541.80 + (gross - 666667) * 0.35;
    }
    
    public String generatePayslipText() {
        NumberFormat currency = NumberFormat.getCurrencyInstance(new Locale("en", "PH"));
        
        StringBuilder sb = new StringBuilder();
        sb.append("\n=========================================\n");
        sb.append("          MOTORPH PAYSLIP\n");
        sb.append("=========================================\n");
        sb.append("Payslip #: ").append(payslipId).append("\n");
        sb.append("Employee: ").append(employee.getFullName()).append("\n");
        sb.append("Position: ").append(employee.getPosition()).append("\n");
        sb.append("Department: ").append(employee.getDepartment()).append("\n");
        sb.append("Period: ").append(payPeriodStart).append(" to ").append(payPeriodEnd).append("\n");
        sb.append("Generated: ").append(generatedDate).append("\n");
        sb.append("-----------------------------------------\n");
        sb.append("Hours Worked: ").append(hoursWorked).append("\n");
        sb.append("Hourly Rate: ").append(currency.format(employee.getHourlyRate())).append("\n");
        sb.append("GROSS PAY: ").append(currency.format(grossPay)).append("\n");
        sb.append("-----------------------------------------\n");
        sb.append("DEDUCTIONS:\n");
        sb.append("  SSS: ").append(currency.format(sssDeduction)).append("\n");
        sb.append("  PhilHealth: ").append(currency.format(philhealthDeduction)).append("\n");
        sb.append("  Pag-IBIG: ").append(currency.format(pagibigDeduction)).append("\n");
        sb.append("  Withholding Tax: ").append(currency.format(taxDeduction)).append("\n");
        sb.append("  TOTAL DEDUCTIONS: ").append(currency.format(totalDeductions)).append("\n");
        sb.append("-----------------------------------------\n");
        sb.append("NET PAY: ").append(currency.format(netPay)).append("\n");
        sb.append("=========================================\n");
        sb.append("Status: ").append(status).append("\n");
        sb.append("=========================================\n");
        
        return sb.toString();
    }
}
