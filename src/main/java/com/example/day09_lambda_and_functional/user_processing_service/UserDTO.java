package com.example.day09_lambda_and_functional.user_processing_service;

public class UserDTO {
    private final String email;
    private final String role;

    public UserDTO(String email, String role) {
        this.email = email;
        this.role = role;
    }

    @Override
    public String toString() {
        return email + " (" + role + ")";
    }
}
