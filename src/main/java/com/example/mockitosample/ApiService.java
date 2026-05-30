package com.example.mockitosample;

import java.util.List;
import java.util.Optional;

public class ApiService {
    private final ApiClient apiClient;

    public ApiService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public List<User> getAllUsers() {
        return apiClient.getUsers();
    }

    public Optional<User> getUserById(Long id) {
        return apiClient.getUser(id);
    }

    public User createUser(User user) {
        return apiClient.createUser(user);
    }

    public boolean deleteUser(Long id) {
        return apiClient.deleteUser(id);
    }
}