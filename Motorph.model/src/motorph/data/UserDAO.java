/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package motorph.data;

/**
 *
 * @author Mark Goyon
 */
import motorph.model.User;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
     private List<User> users;
    private CSVFileHandler csvHandler;
    private static final String USER_FILE = "users.csv";
    
    public UserDAO() {
        this.users = new ArrayList<>();
        this.csvHandler = new CSVFileHandler();
        loadUsers();
    }
    
    private void loadUsers() {
        List<String[]> data = csvHandler.readCSV(USER_FILE);
        if(data.isEmpty()) {
            createSampleUsers();
        } else {
            // Parse CSV data into User objects
            for(String[] row : data) {
                if(row.length >= 6) {
                    User user = new User(
                        Integer.parseInt(row[0]),
                        row[1],
                        row[2],
                        row[3],
                        row[4]
                    );
                    user.setActive(Boolean.parseBoolean(row[5]));
                    users.add(user);
                }
            }
        }
    }
    
    private void createSampleUsers() {
        users.add(new User(1, "admin", "admin123", "admin@motorph.com", "ADMIN"));
        users.add(new User(2, "mgarcia", "pass123", "manuel.garcia@motorph.com", "Chief Executive Officer"));
        users.add(new User(3, "alim", "pass123", "antonio.lim@motorph.com", "Chief Operation Officer"));
        
        saveAllUsers();
    }
    
    public User findById(int id) {
        for(User user : users) {
            if(user.getUserId() == id) {
                return user;
            }
        }
        return null;
    }
    
    public User findByUsername(String username) {
        for(User user : users) {
            if(user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }
    
    public boolean updateUser(User updatedUser) {
        for(int i = 0; i < users.size(); i++) {
            if(users.get(i).getUserId() == updatedUser.getUserId()) {
                users.set(i, updatedUser);
                saveAllUsers();
                return true;
            }
        }
        return false;
    }
    
    private void saveAllUsers() {
        List<String[]> data = new ArrayList<>();
        data.add(new String[]{"userId","username","password","email","role","isActive"});
        
        for(User user : users) {
            data.add(new String[]{
                String.valueOf(user.getUserId()),
                user.getUsername(),
                user.getPassword(),
                user.getEmail(),
                user.getRole(),
                String.valueOf(user.isActive())
            });
        }
        
        csvHandler.writeCSV(USER_FILE, data);
    }
}

