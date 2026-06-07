package com.example.mockitosample;

import java.util.List;
import java.util.Optional;

public class UserService {
    private UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public List<User> getAllUsers() {
        return userRepository.getAllUsers();
    }
    
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public List<String> getAllUserNames() {
        return userRepository.getAllUsers().stream()
            .map(user -> user.getName())
            .toList();
    }
    
    public boolean addUser(String name) {
        return userRepository.addUser(new User(name));
    }
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    
    public User createUser(User user) {
        if (userRepository.addUser(user)) {
            return user;
        }
        return null;
    }
}