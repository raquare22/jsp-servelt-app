package com.example.service;

/**
 * Service layer
 * - Contains business logic
 * - Keeps servlet thin
 */
public class AuthService {

    public boolean authenticate(String username, String password) {
        // Hardcoded for demo (replace with DAO later)
        return "admin".equals(username) && "admin".equals(password);
    }
}

