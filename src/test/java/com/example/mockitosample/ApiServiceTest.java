package com.example.mockitosample;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class ApiServiceTest {
    
    @Mock
    private ApiClient apiClient;
    
    @InjectMocks
    private ApiService apiService;
    
    
    @Test
    void testGetAllUsers() {
        // Arrange
        User user1 = new User(1L, "Alice", "alice@example.com");
        User user2 = new User(2L, "Bob", "bob@example.com");
        List<User> expectedUsers = Arrays.asList(user1, user2);
        
        when(apiClient.getUsers()).thenReturn(expectedUsers);
        
        // Act
        List<User> actualUsers = apiService.getAllUsers();
        
        // Assert
        assertNotNull(actualUsers);
        assertEquals(2, actualUsers.size());
        assertEquals("Alice", actualUsers.get(0).getName());
        assertEquals("Bob", actualUsers.get(1).getName());
        verify(apiClient, times(1)).getUsers(); // Verify the method was called exactly once
    }
    
    @Test
    void testGetUserById_Success() {
        // Arrange
        Long userId = 1L;
        User expectedUser = new User(userId, "Alice", "alice@example.com");
        
        when(apiClient.getUser(userId)).thenReturn(Optional.of(expectedUser));
        
        // Act
        Optional<User> actualUser = apiService.getUserById(userId);
        
        // Assert
        assertTrue(actualUser.isPresent());
        assertEquals("Alice", actualUser.get().getName());
        verify(apiClient, times(1)).getUser(userId);
    }
    
    @Test
    void testGetUserById_NotFound() {
        // Arrange
        Long userId = 999L;
        
        when(apiClient.getUser(userId)).thenReturn(Optional.empty());
        
        // Act
        Optional<User> actualUser = apiService.getUserById(userId);
        
        // Assert
        assertFalse(actualUser.isPresent());
        verify(apiClient, times(1)).getUser(userId);
    }
    
    @Test
    void testCreateUser() {
        // Arrange
        User newUser = new User(0L, "Charlie", "charlie@example.com");
        User createdUser = new User(3L, "Charlie", "charlie@example.com"); // Simulate server-generated ID
        
        when(apiClient.createUser(newUser)).thenReturn(createdUser);
        
        // Act
        User actualCreatedUser = apiService.createUser(newUser);
        
        // Assert
        assertNotNull(actualCreatedUser.getId());
        assertEquals("Charlie", actualCreatedUser.getName());
        verify(apiClient, times(1)).createUser(newUser);
    }
    
    @Test
    void testDeleteUser_Success() {
        // Arrange
        Long userId = 1L;
        
        when(apiClient.deleteUser(userId)).thenReturn(true);
        
        // Act
        boolean result = apiService.deleteUser(userId);
        
        // Assert
        assertTrue(result);
        verify(apiClient, times(1)).deleteUser(userId);
    }
    
    @Test
    void testDeleteUser_Failure() {
        // Arrange
        Long userId = 999L;
        
        when(apiClient.deleteUser(userId)).thenReturn(false);
        
        // Act
        boolean result = apiService.deleteUser(userId);
        
        // Assert
        assertFalse(result);
        verify(apiClient, times(1)).deleteUser(userId);
    }
}