package smartfood.service;

import smartfood.domain.User;
import java.util.ArrayList;
import java.util.List;

public class AuthService {
    private List<User> users = new ArrayList<>();

    public void registerUser(User user) 
    {
        users.add(user);
    }

    public User login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user; 
            }
        }
        throw new IllegalArgumentException("Invalid username or password"); 
    }
}