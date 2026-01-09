package com.example.day09_lambda_and_functional.user_processing_service;

import java.util.List;

public class UserService {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User("admin@test.com", "ADMIN", true, 1),
                new User("user1@test.com", "USER", true, 2),
                new User("blocked@test.com", "USER", false, 0),
                new User("hacker@test.com", "USER", true, 8)
        );


        users.stream()                                                  // STREAM
                .filter(UserRules.CAN_LOGIN)    // Predicate (Rule)
                .map(UserMapper.TO_DTO)                                 // Function (Mapping)
                .forEach(UserActions.LOG_USER);                         // Consumer (Action)
    }

}
