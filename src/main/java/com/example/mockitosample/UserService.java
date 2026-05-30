package com.example.mockitosample;

import java.util.List;
import java.util.ArrayList;

public class UserService {
    private UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public List<String> getAllUserNames() {
        return userRepository.getAllUsers().stream()
            .map(user -> user.getName())
            .toList();
    }
    
    public String getUserById(Long id) {
        return userRepository.findById(id).map(user -> user.getName()).orElse("User not found");
    }
    
    public boolean addUser(String name) {
        return userRepository.addUser(new User(name));
    }
}