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

public class Employee extends User {
    // Encapsulated fields
    private int employeeId;
    private String firstName;
    private String lastName;
    private Date birthDate;
    private String position;
    private String department;
    private double hourlyRate;
    private Date hireDate;
    private String sssNumber;
    private String philhealthNumber;
    private String pagibigNumber;
    private String tinNumber;
    private String bankAccount;
    private int leaveCredits;
    
    // Constructor
    public Employee(int userId, String username, String password, String email, 
                    String role, int employeeId, String firstName, String lastName) {
        super(userId, username, password, email, role);
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.leaveCredits = 15; // Default leave credits
    }
    
    // Getters and Setters
    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { 
        if(hourlyRate > 0) {
            this.hourlyRate = hourlyRate;
        }
    }
    
    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
    
    public String getSssNumber() { return sssNumber; }
    public void setSssNumber(String sssNumber) { this.sssNumber = sssNumber; }
    
    public String getPhilhealthNumber() { return philhealthNumber; }
    public void setPhilhealthNumber(String philhealthNumber) { this.philhealthNumber = philhealthNumber; }
    
    public String getPagibigNumber() { return pagibigNumber; }
    public void setPagibigNumber(String pagibigNumber) { this.pagibigNumber = pagibigNumber; }
    
    public String getTinNumber() { return tinNumber; }
    public void setTinNumber(String tinNumber) { this.tinNumber = tinNumber; }
    
    public String getBankAccount() { return bankAccount; }
    public void setBankAccount(String bankAccount) { this.bankAccount = bankAccount; }
    
    public int getLeaveCredits() { return leaveCredits; }
    public void setLeaveCredits(int leaveCredits) { 
        if(leaveCredits >= 0) {
            this.leaveCredits = leaveCredits;
        }
    }
    
    // Business methods
    public double calculateGrossPay(double hoursWorked) {
        if(hoursWorked < 0) return 0;
        double regularHours = Math.min(hoursWorked, 40);
        double overtimeHours = Math.max(hoursWorked - 40, 0);
        
        double regularPay = regularHours * hourlyRate;
        double overtimePay = overtimeHours * hourlyRate * 1.5;
        
        return regularPay + overtimePay;
    }
    
    public boolean deductLeaveCredits(int days) {
        if(days <= leaveCredits) {
            leaveCredits -= days;
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "Employee{" + "employeeId=" + employeeId + ", name=" + getFullName() + 
               ", position=" + position + ", department=" + department + '}';
    }
}

