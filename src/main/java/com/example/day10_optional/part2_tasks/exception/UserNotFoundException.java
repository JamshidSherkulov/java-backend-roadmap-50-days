package com.example.day10_optional.part2_tasks.exception;

public class UserNotFoundException extends RuntimeException{
    public UserNotFoundException(String email) {
        super("User not found with email: " + email);
    }
}
