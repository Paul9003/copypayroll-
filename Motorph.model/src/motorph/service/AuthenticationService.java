/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.service;

/**
 *
 * @author Mark Goyon
 */

import motorph.model.User;
import motorph.data.UserDAO;

public class AuthenticationService {

   private UserDAO userDAO;
    private User currentUser;
    
    public AuthenticationService() {
        this.userDAO = new UserDAO();
        this.currentUser = null;
    }
    
    // Polymorphic method - different behaviors based on login type
    public User login(String username, String password) {
        return login(username, password, "STANDARD");
    }
    
    public User login(String username, String password, String loginType) {
        User user = userDAO.findByUsername(username);
        
        if(user != null && user.authenticate(password)) {
            // Different behavior based on login type
            if("ADMIN".equals(loginType) && !"ADMIN".equals(user.getRole())) {
                System.out.println("Admin login not allowed for non-admin users");
                return null;
            }
            
            if("BIOMETRIC".equals(loginType)) {
                // Biometric login would have additional verification
                System.out.println("Biometric verification successful");
            }
            
            currentUser = user;
            user.setLastLogin(new java.util.Date());
            userDAO.updateUser(user);
            
            System.out.println("Login successful. Welcome " + user.getUsername());
            return user;
        }
        
        System.out.println("Login failed. Invalid credentials.");
        return null;
    }
    
    public boolean logout() {
        if(currentUser != null) {
            System.out.println("Goodbye " + currentUser.getUsername());
            currentUser = null;
            return true;
        }
        return false;
    }
    
    public User getCurrentUser() {
        return currentUser;
    }
    
    public boolean isLoggedIn() {
        return currentUser != null;
    }
    
    public boolean hasPermission(String action) {
        return currentUser != null && currentUser.hasPermission(action);
    }
} 

