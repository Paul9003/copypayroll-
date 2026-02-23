/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.controller;

/**
 *
 * @author Mark Goyon
 */
import motorph.model.User;
import motorph.service.AuthenticationService;
import motorph.data.UserDAO;

public class UserController {
    private AuthenticationService authService;
    private UserDAO userDAO;
    
    public UserController() {
        this.authService = new AuthenticationService();
        this.userDAO = new UserDAO();
    }
    
    public User login(String username, String password) {
        return authService.login(username, password);
    }
    
    public User login(String username, String password, String loginType) {
        return authService.login(username, password, loginType);
    }
    
    public boolean logout() {
        return authService.logout();
    }
    
    public User getCurrentUser() {
        return authService.getCurrentUser();
    }
    
    public boolean isLoggedIn() {
        return authService.isLoggedIn();
    }
    
    public boolean hasPermission(String action) {
        return authService.hasPermission(action);
    }
    
    public User getUserById(int userId) {
        return userDAO.findById(userId);
    }
    
    public User getUserByUsername(String username) {
        return userDAO.findByUsername(username);
    }
    
    public boolean updateUser(User user) {
        if(hasPermission("UPDATE_USER")) {
            return userDAO.updateUser(user);
        }
        System.out.println("Permission denied: Cannot update user");
        return false;
    }
}

