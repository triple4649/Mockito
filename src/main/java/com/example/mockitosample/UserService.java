package com.example.mockitosample;

import java.util.List;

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
    
    public User getUser(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    
    public boolean addUser(String name) {
        return userRepository.addUser(new User(name));
    }
    
    public User createUser(User user) {
        if (userRepository.addUser(user)) {
            return user;
        }
        return null;
    }
}