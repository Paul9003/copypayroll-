/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.data;

/**
 *
 * @author Mark Goyon
 */
import motorph.model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
      private List<Employee> employees;
    private CSVFileHandler csvHandler;
    private static final String EMPLOYEE_FILE = "employees.csv";
    
    public EmployeeDAO() {
        this.employees = new ArrayList<>();
        this.csvHandler = new CSVFileHandler();
        loadEmployees();
    }
    
    private void loadEmployees() {
        // Load from CSV if exists, otherwise create sample data
        List<String[]> data = csvHandler.readCSV(EMPLOYEE_FILE);
        if(data.isEmpty()) {
            createSampleEmployees();
        } else {
            // Parse CSV data into Employee objects
            for(String[] row : data) {
                // Parse logic here
                // This would map CSV columns to Employee fields
            }
        }
    }
    
    private void createSampleEmployees() {
        // Create admin user
        Employee admin = new Employee(1, "admin", "admin123", "admin@motorph.com", 
                                      "ADMIN", 1001, "Admin", "User");
        admin.setPosition("System Administrator");
        admin.setDepartment("IT");
        admin.setHourlyRate(250.0);
        admin.setLeaveCredits(15);
        employees.add(admin);
        
        // Create manager
        Employee manager = new Employee(2, "mgarcia", "pass123", "manuel.garcia@motorph.com", 
                                        "CEO", 1002, "Manuel III", "Garcia");
        manager.setPosition("Chief Executive Office");
        manager.setDepartment("Operations");
        manager.setHourlyRate(200.0);
        manager.setLeaveCredits(15);
        employees.add(manager);
        
        // Create regular employee
        Employee emp = new Employee(3, "alim", "pass123", "antonio.lim@motorph.com", 
                                    "COO", 1003, "Antonio", "Lim");
        emp.setPosition("Chief Operating Officer");
        emp.setDepartment("IT");
        emp.setHourlyRate(150.0);
        emp.setLeaveCredits(15);
        employees.add(emp);
        
        // Save to CSV
        saveAllEmployees();
    }
    
    public boolean saveEmployee(Employee employee) {
        if(findById(employee.getEmployeeId()) == null) {
            employees.add(employee);
            saveAllEmployees();
            return true;
        }
        return false;
    }
    
    public Employee findById(int id) {
        for(Employee emp : employees) {
            if(emp.getEmployeeId() == id) {
                return emp;
            }
        }
        return null;
    }
    
    public Employee findByUsername(String username) {
        for(Employee emp : employees) {
            if(emp.getUsername().equals(username)) {
                return emp;
            }
        }
        return null;
    }
    
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }
    
    public List<Employee> getEmployeesByDepartment(String department) {
        List<Employee> deptEmployees = new ArrayList<>();
        for(Employee emp : employees) {
            if(department.equals(emp.getDepartment())) {
                deptEmployees.add(emp);
            }
        }
        return deptEmployees;
    }
    
    public boolean updateEmployee(Employee updatedEmployee) {
        for(int i = 0; i < employees.size(); i++) {
            if(employees.get(i).getEmployeeId() == updatedEmployee.getEmployeeId()) {
                employees.set(i, updatedEmployee);
                saveAllEmployees();
                return true;
            }
        }
        return false;
    }
    
    public boolean deleteEmployee(int id) {
        Employee emp = findById(id);
        if(emp != null) {
            employees.remove(emp);
            saveAllEmployees();
            return true;
        }
        return false;
    }
    
    private void saveAllEmployees() {
        List<String[]> data = new ArrayList<>();
        // Add header
        data.add(new String[]{"userId","username","password","email","role",
                              "employeeId","firstName","lastName","position",
                              "department","hourlyRate","leaveCredits"});
        
        // Add employee data
        for(Employee emp : employees) {
            data.add(new String[]{
                String.valueOf(emp.getUserId()),
                emp.getUsername(),
                emp.getPassword(),
                emp.getEmail(),
                emp.getRole(),
                String.valueOf(emp.getEmployeeId()),
                emp.getFirstName(),
                emp.getLastName(),
                emp.getPosition(),
                emp.getDepartment(),
                String.valueOf(emp.getHourlyRate()),
                String.valueOf(emp.getLeaveCredits())
            });
        }
        
        csvHandler.writeCSV(EMPLOYEE_FILE, data);
    }
}
