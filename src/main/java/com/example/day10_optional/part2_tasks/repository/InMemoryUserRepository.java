package com.example.day10_optional.part2_tasks.repository;

import com.example.day10_optional.part2_tasks.modul.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryUserRepository implements UserRepository {

    private final Map<Long, User> users = new HashMap<>();

    public InMemoryUserRepository() {
        users.put(1L, new User(1L, "active@test.com", true, 100L));
        users.put(2L, new User(2L, "inactive@test.com", false, 200L));
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return users.values().stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst();
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }
}
