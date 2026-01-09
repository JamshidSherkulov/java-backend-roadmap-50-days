package com.example.day10_optional.mini_project.dto;

import com.example.day10_optional.mini_project.model.User;

public class UserDTO {
    private Long id;
    private String email;

    public UserDTO(Long id, String email) {
        this.id = id;
        this.email = email;
    }

    public static UserDTO toDTO(User user) {
        return new UserDTO(user.getId(), user.getEmail());
    }

    @Override
    public String toString() {
        return "UserDTO{" +
                "id=" + id +
                ", email='" + email + '\'' +
                '}';
    }
}
