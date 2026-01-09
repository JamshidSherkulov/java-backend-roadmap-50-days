package com.example.day10_optional.mini_project.repository;

import com.example.day10_optional.mini_project.model.User;

import java.util.Map;
import java.util.Optional;

public class InMemoryUserRepository implements UserRepository {
    private final Map<Long, User> users = Map.of(
            1L, new User(1L, "jamshid@test.com", true),
            2L, new User(2L, "mike@test.com", true),
            3L, new User(3L, "sarah@test.com", false)
    );

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst();
    }
}
