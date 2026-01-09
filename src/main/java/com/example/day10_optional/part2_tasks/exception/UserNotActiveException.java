package com.example.day10_optional.part2_tasks.exception;

public class UserNotActiveException extends RuntimeException{
    public UserNotActiveException() {
        super("User is not acitve");
    }
}
