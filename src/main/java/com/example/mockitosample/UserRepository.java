package com.example.mockitosample;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    List<User> getAllUsers();
    
    Optional<User> findById(Long id);
    
    boolean addUser(User user);
    
    default void deleteById(Long id) {
        // Default implementation - to be implemented by concrete classes
    }
    
    default User createUser(User user) {
        if (addUser(user)) {
            return user;
        }
        return null;
    }
}