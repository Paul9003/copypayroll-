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
import motorph.model.LeaveRequest;
import motorph.data.EmployeeDAO;
import motorph.data.CSVFileHandler;

import java.util.ArrayList;
import java.util.List;

public class LeaveService {
     private List<LeaveRequest> leaveRequests;
    private EmployeeDAO employeeDAO;
    private CSVFileHandler csvHandler;
    
    public LeaveService() {
        this.leaveRequests = new ArrayList<>();
        this.employeeDAO = new EmployeeDAO();
        this.csvHandler = new CSVFileHandler();
    }
    
    public boolean fileLeave(LeaveRequest request) {
        Employee employee = request.getEmployee();
        
        // Check if employee exists
        if(employee == null) return false;
        
        // Check leave balance
        int daysRequested = request.calculateDays();
        if(employee.getLeaveCredits() < daysRequested) {
            System.out.println("Insufficient leave credits. Available: " + 
                               employee.getLeaveCredits() + ", Requested: " + daysRequested);
            return false;
        }
        
        // Save request
        leaveRequests.add(request);
        System.out.println("Leave request filed successfully. Request ID: " + 
                          request.getRequestId());
        return true;
    }
    
    public boolean approveLeave(int requestId, String approver) {
        for(LeaveRequest request : leaveRequests) {
            if(request.getRequestId() == requestId) {
                boolean approved = request.approveRequest(approver);
                if(approved) {
                    // Deduct leave credits
                    Employee emp = request.getEmployee();
                    emp.deductLeaveCredits(request.calculateDays());
                    employeeDAO.updateEmployee(emp);
                    
                    System.out.println("Leave request " + requestId + " approved.");
                }
                return approved;
            }
        }
        System.out.println("Leave request " + requestId + " not found.");
        return false;
    }
    
    public boolean rejectLeave(int requestId, String approver, String remarks) {
        for(LeaveRequest request : leaveRequests) {
            if(request.getRequestId() == requestId) {
                boolean rejected = request.rejectRequest(approver, remarks);
                if(rejected) {
                    System.out.println("Leave request " + requestId + " rejected.");
                }
                return rejected;
            }
        }
        return false;
    }
    
    public List<LeaveRequest> getPendingRequests() {
        List<LeaveRequest> pending = new ArrayList<>();
        for(LeaveRequest request : leaveRequests) {
            if("PENDING".equals(request.getStatus())) {
                pending.add(request);
            }
        }
        return pending;
    }
    
    public List<LeaveRequest> getEmployeeRequests(int employeeId) {
        List<LeaveRequest> employeeRequests = new ArrayList<>();
        for(LeaveRequest request : leaveRequests) {
            if(request.getEmployee().getEmployeeId() == employeeId) {
                employeeRequests.add(request);
            }
        }
        return employeeRequests;
    }
    
    public int checkLeaveBalance(int employeeId) {
        Employee emp = employeeDAO.findById(employeeId);
        if(emp != null) {
            return emp.getLeaveCredits();
        }
        return -1;
    }
}
