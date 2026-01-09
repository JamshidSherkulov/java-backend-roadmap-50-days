package com.example.day09_lambda_and_functional.user_processing_service;

public class User {
    private final String email;
    private final String role;
    private final boolean active;
    private final int loginAttempts;

    public User(String email, String role, boolean active, int loginAttempts) {
        this.email = email;
        this.role = role;
        this.active = active;
        this.loginAttempts = loginAttempts;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public boolean isActive() {
        return active;
    }

    public int getLoginAttempts() {
        return loginAttempts;
    }
}
