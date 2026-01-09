package com.example.day10_optional.part2_tasks.dto;

import com.example.day10_optional.part2_tasks.modul.User;

public class UserDTO {
    private Long id;
    private String email;

    public UserDTO(Long id, String email) {
        this.id = id;
        this.email = email;
    }

    public static UserDTO from(User user) {
        return new UserDTO(user.getId(), user.getEmail());
    }

    @Override
    public String toString() {
        return "UserDto{id=" + id + ", email='" + email + "'}";
    }
}
