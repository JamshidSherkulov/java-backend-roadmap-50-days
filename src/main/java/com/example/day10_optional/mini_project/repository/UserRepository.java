package com.example.day10_optional.mini_project.repository;

import com.example.day10_optional.mini_project.model.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
}
