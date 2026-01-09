package com.example.day09_lambda_and_functional.user_processing_service;

import java.util.function.Consumer;

public final class UserActions {
    public UserActions() {}

    public static final Consumer<UserDTO> LOG_USER =
            dto -> System.out.println("Allowed user: " + dto);
}
