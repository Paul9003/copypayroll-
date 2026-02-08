/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorphapp;

/**
 *
 * @author Mark Goyon
 */
public class Employee {
    private String employeeId;
    private String lastName;
    private String firstName;
    private String middleName;
    private String position;
    private String department;
    private double basicSalary;
    private double hourlyRate;
    private String email;
    private String phone;
    
    // Constructor
    public Employee(String employeeId, String lastName, String firstName, 
                   String middleName, String position, String department,
                   double basicSalary, double hourlyRate, String email, String phone) {
        this.employeeId = employeeId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.position = position;
        this.department = department;
        this.basicSalary = basicSalary;
        this.hourlyRate = hourlyRate;
        this.email = email;
        this.phone = phone;
    }
    
    // Getters and Setters (Encapsulation)
    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public double getBasicSalary() { return basicSalary; }
    public void setBasicSalary(double basicSalary) { 
        if (basicSalary >= 0) this.basicSalary = basicSalary; 
    }
    
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { 
        if (hourlyRate >= 0) this.hourlyRate = hourlyRate; 
    }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    @Override
    public String toString() {
        return employeeId + "," + lastName + "," + firstName + "," + middleName + "," +
               position + "," + department + "," + basicSalary + "," + hourlyRate + "," +
               email + "," + phone;
    }
    
    public String toCSVFormat() {
        return String.format("%s,%s,%s,%s,%s,%s,%.2f,%.2f,%s,%s",
                employeeId, lastName, firstName, middleName, position, 
                department, basicSalary, hourlyRate, email, phone);
    }
}
    

