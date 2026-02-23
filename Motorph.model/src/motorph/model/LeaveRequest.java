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
import java.util.concurrent.TimeUnit;

public class LeaveRequest {
    // Encapsulated fields
    private int requestId;
    private Employee employee;
    private Date startDate;
    private Date endDate;
    private String leaveType;
    private String reason;
    private String status;
    private Date dateFiled;
    private String approvedBy;
    private Date approvalDate;
    private String remarks;
    
    // Constructor
    public LeaveRequest(int requestId, Employee employee, Date startDate, 
                       Date endDate, String leaveType, String reason) {
        this.requestId = requestId;
        this.employee = employee;
        this.startDate = startDate;
        this.endDate = endDate;
        this.leaveType = leaveType;
        this.reason = reason;
        this.status = "PENDING";
        this.dateFiled = new Date();
    }
    
    // Getters and Setters
    public int getRequestId() { return requestId; }
    public void setRequestId(int requestId) { this.requestId = requestId; }
    
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { 
        if(startDate != null) {
            this.startDate = startDate;
        }
    }
    
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { 
        if(endDate != null && endDate.after(startDate)) {
            this.endDate = endDate;
        }
    }
    
    public String getLeaveType() { return leaveType; }
    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }
    
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public Date getDateFiled() { return dateFiled; }
    
    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }
    
    public Date getApprovalDate() { return approvalDate; }
    public void setApprovalDate(Date approvalDate) { this.approvalDate = approvalDate; }
    
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    
    // Business methods
    public int calculateDays() {
        if(startDate == null || endDate == null) return 0;
        long diffInMillies = endDate.getTime() - startDate.getTime();
        return (int) TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS) + 1;
    }
    
    public boolean approveRequest(String approver) {
        if("PENDING".equals(status)) {
            this.status = "APPROVED";
            this.approvedBy = approver;
            this.approvalDate = new Date();
            return true;
        }
        return false;
    }
    
    public boolean rejectRequest(String approver, String remarks) {
        if("PENDING".equals(status)) {
            this.status = "REJECTED";
            this.approvedBy = approver;
            this.approvalDate = new Date();
            this.remarks = remarks;
            return true;
        }
        return false;
    }
    
    public boolean cancelRequest() {
        if("PENDING".equals(status)) {
            this.status = "CANCELLED";
            return true;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "LeaveRequest{" + "requestId=" + requestId + ", employee=" + 
               employee.getFullName() + ", days=" + calculateDays() + 
               ", status=" + status + '}';
    }
}
