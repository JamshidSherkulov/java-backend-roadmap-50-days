package com.example.day10_optional.mini_project;

import com.example.day10_optional.mini_project.repository.InMemoryUserRepository;
import com.example.day10_optional.mini_project.repository.UserRepository;
import com.example.day10_optional.mini_project.service.UserService;

public class TestMiniProjectDay10 {
    public static void main(String[] args) {
        UserRepository userRepository = new InMemoryUserRepository();
        UserService userService = new UserService(userRepository);

        System.out.println(userService.getUserByEmail("jamshid@test.com"));
    }
}
