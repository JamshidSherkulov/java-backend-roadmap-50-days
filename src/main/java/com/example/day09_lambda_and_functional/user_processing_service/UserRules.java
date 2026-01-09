package com.example.day09_lambda_and_functional.user_processing_service;

import java.util.function.Predicate;

public final class UserRules {

    public UserRules() {}

    public static final Predicate<User> IS_ACTIVE = User::isActive;

    public static final Predicate<User> CAN_LOGIN =
            u -> u.isActive() && u.getLoginAttempts() < 5;

    public static final Predicate<User> IS_ADMIN =
            u -> "ADMIN".equalsIgnoreCase(u.getRole());
}
