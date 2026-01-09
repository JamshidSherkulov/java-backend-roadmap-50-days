package com.example.day09_lambda_and_functional.user_processing_service;

import java.util.function.Function;

public final class UserMapper {
    public UserMapper() {}

    public final static Function<User, UserDTO> TO_DTO =
        user -> new UserDTO(user.getEmail(), user.getRole());
}
