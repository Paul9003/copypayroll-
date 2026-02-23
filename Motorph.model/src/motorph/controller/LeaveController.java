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
import motorph.model.LeaveRequest;
import motorph.service.LeaveService;
import motorph.data.EmployeeDAO;

import java.util.Date;
import java.util.List;

public class LeaveController {
    private LeaveService leaveService;
    private EmployeeDAO employeeDAO;
    private int nextRequestId = 1;
    
    public LeaveController() {
        this.leaveService = new LeaveService();
        this.employeeDAO = new EmployeeDAO();
    }
    
    public LeaveRequest fileLeave(int employeeId, Date startDate, Date endDate, 
                                  String leaveType, String reason) {
        Employee emp = employeeDAO.findById(employeeId);
        
        if(emp == null) {
            System.out.println("Employee not found with ID: " + employeeId);
            return null;
        }
        
        LeaveRequest request = new LeaveRequest(nextRequestId++, emp, startDate, 
                                               endDate, leaveType, reason);
        
        if(leaveService.fileLeave(request)) {
            System.out.println("Leave request filed successfully. Request ID: " + 
                              request.getRequestId());
            return request;
        }
        
        return null;
    }
    
    public boolean approveLeave(int requestId) {
        User currentUser = getUserController().getCurrentUser();
        if(currentUser != null && (currentUser.hasPermission("APPROVE_LEAVE"))) {
            return leaveService.approveLeave(requestId, currentUser.getUsername());
        }
        System.out.println("Permission denied: Cannot approve leave");
        return false;
    }
    
    public boolean rejectLeave(int requestId, String remarks) {
        User currentUser = getUserController().getCurrentUser();
        if(currentUser != null && (currentUser.hasPermission("APPROVE_LEAVE"))) {
            return leaveService.rejectLeave(requestId, currentUser.getUsername(), remarks);
        }
        System.out.println("Permission denied: Cannot reject leave");
        return false;
    }
    
    public List<LeaveRequest> getPendingRequests() {
        return leaveService.getPendingRequests();
    }
    
    public List<LeaveRequest> getEmployeeRequests(int employeeId) {
        return leaveService.getEmployeeRequests(employeeId);
    }
    
    public int checkLeaveBalance(int employeeId) {
        return leaveService.checkLeaveBalance(employeeId);
    }
    
    public void displayLeaveRequests(List<LeaveRequest> requests) {
        if(requests.isEmpty()) {
            System.out.println("No leave requests found.");
            return;
        }
        
        System.out.println("\n=== LEAVE REQUESTS ===");
        System.out.println(String.format("%-10s %-20s %-12s %-12s %-10s %-15s %s",
                          "ID", "Employee", "Start Date", "End Date", "Days", 
                          "Type", "Status"));
        System.out.println("--------------------------------------------------------------------------------");
        
        for(LeaveRequest req : requests) {
            System.out.println(String.format("%-10d %-20s %-12s %-12s %-10d %-15s %s",
                              req.getRequestId(),
                              req.getEmployee().getFullName(),
                              req.getStartDate(),
                              req.getEndDate(),
                              req.calculateDays(),
                              req.getLeaveType(),
                              req.getStatus()));
        }
    }
    
    private UserController getUserController() {
        return new UserController();
    }
}

