package com.example.mockitosample;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserControllerTest {
    
    @Mock
    private UserService userService;
    
    @InjectMocks
    private UserController userController;
    
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    void testGetAllUsers() {
        // Arrange
        User user1 = new User(1L, "John Doe", "john@example.com");
        User user2 = new User(2L, "Jane Smith", "jane@example.com");
        List<User> expectedUsers = Arrays.asList(user1, user2);
        
        when(userService.getUsers()).thenReturn(expectedUsers);
        
        // Act
        ResponseEntity<List<User>> response = userController.getAllUsers();
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
        verify(userService, times(1)).getUsers();
    }
    
    @Test
    void testGetUserById_Success() {
        // Arrange
        Long userId = 1L;
        User expectedUser = new User(userId, "John Doe", "john@example.com");
        
        when(userService.getUser(userId)).thenReturn(expectedUser);
        
        // Act
        ResponseEntity<User> response = userController.getUserById(userId);
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(userId, response.getBody().getId());
        assertEquals("John Doe", response.getBody().getName());
        verify(userService, times(1)).getUser(userId);
    }
    
    @Test
    void testGetUserById_NotFound() {
        // Arrange
        Long userId = 999L;
        
        when(userService.getUser(userId)).thenReturn(null);
        
        // Act
        ResponseEntity<User> response = userController.getUserById(userId);
        
        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
        verify(userService, times(1)).getUser(userId);
    }
    
    @Test
    void testCreateUser() {
        // Arrange
        User newUser = new User(null, "Bob Johnson", "bob@example.com");
        User savedUser = new User(3L, "Bob Johnson", "bob@example.com");
        
        when(userService.createUser(newUser)).thenReturn(savedUser);
        
        // Act
        ResponseEntity<User> response = userController.createUser(newUser);
        
        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(3L, response.getBody().getId());
        verify(userService, times(1)).createUser(newUser);
    }
    
    @Test
    void testDeleteUser_Success() {
        // Arrange
        Long userId = 1L;
        
        doNothing().when(userService).deleteUser(userId);
        
        // Act
        ResponseEntity<Void> response = userController.deleteUser(userId);
        
        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(userService, times(1)).deleteUser(userId);
    }
}