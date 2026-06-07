package com.example.mockitosample;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class UserServiceTest {
    
    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private UserService userService;
    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    void testGetAllUserNames() {
        // Arrange
        User user1 = new User(1L, "Alice");
        User user2 = new User(2L, "Bob");
        List<User> users = Arrays.asList(user1, user2);
        
        when(userRepository.getAllUsers()).thenReturn(users);
        
        // Act
        List<String> userNames = userService.getAllUserNames();
        
        // Assert
        assertEquals(2, userNames.size());
        assertTrue(userNames.contains("Alice"));
        assertTrue(userNames.contains("Bob"));
        verify(userRepository).getAllUsers();
    }
    
    @Test
    void testGetUserById() {
        // Arrange
        User user = new User(1L, "Alice", "alice@example.com");
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.findById(999L)).thenReturn(Optional.empty());
        
        // Act
        String name1 = userService.getUserById(1L);
        String name2 = userService.getUserById(999L);
        
        // Assert
        assertEquals("Alice", name1);
        assertEquals("User not found", name2);
        verify(userRepository).findById(1L);
        verify(userRepository).findById(999L);
    }
    
    @Test
    void testAddUser() {
        // Arrange
        when(userRepository.addUser(any(User.class))).thenReturn(true);
        
        // Act
        boolean result = userService.addUser("Charlie");
        
        // Assert
        assertTrue(result);
        verify(userRepository).addUser(argThat(user -> "Charlie".equals(user.getName())));
    }
}