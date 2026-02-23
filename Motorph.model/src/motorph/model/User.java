/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.model;

/**
 *
 * @author Mark Goyon
 */
// User.java (Base class for Inheritance)

// User.java (Base class for Inheritance)

 
import java.util.Date;

public class User {
    // Encapsulated fields - private access
    private int userId;
    private String username;
    private String password;
    private String email;
    private String role;
    private Date lastLogin;
    private boolean isActive;
    
    // Constructor
    public User(int userId, String username, String password, String email, String role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
        this.isActive = true;
        this.lastLogin = null;
    }
    
    // Getters and Setters (Encapsulation)
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { 
        if(username != null && !username.trim().isEmpty()) {
            this.username = username;
        }
    }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { 
        // In real app, this would be hashed
        this.password = password; 
    }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { 
        if(email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            this.email = email;
        }
    }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public Date getLastLogin() { return lastLogin; }
    public void setLastLogin(Date lastLogin) { this.lastLogin = lastLogin; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    
    // Business methods
    public boolean authenticate(String password) {
        return this.password.equals(password) && isActive;
    }
    
    public boolean hasPermission(String action) {
        // Simplified permission check
        if("ADMIN".equals(role)) return true;
        if("MANAGER".equals(role) && !action.contains("ADMIN")) return true;
        if("EMPLOYEE".equals(role) && (action.equals("VIEW_PAYSLIP") || 
                                         action.equals("FILE_LEAVE"))) return true;
        return false;
    }
    
    @Override
    public String toString() {
        return "User{" + "userId=" + userId + ", username=" + username + 
               ", role=" + role + ", active=" + isActive + '}';
    }
}
