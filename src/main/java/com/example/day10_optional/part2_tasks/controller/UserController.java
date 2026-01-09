package com.example.day10_optional.part2_tasks.controller;

import com.example.day10_optional.part2_tasks.dto.UserDTO;
import com.example.day10_optional.part2_tasks.service.UserService;

public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public UserDTO getUser(String email) {
        return userService.getActiveUserDTO(email);
    }
}
