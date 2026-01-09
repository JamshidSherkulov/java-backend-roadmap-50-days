package com.example.day10_optional.mini_project.exception;

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException(String email) {
        super("Email is invalid: " + email);
    }
}
