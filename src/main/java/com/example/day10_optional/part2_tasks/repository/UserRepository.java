package com.example.day10_optional.part2_tasks.repository;

import com.example.day10_optional.part2_tasks.modul.User;

import java.util.Optional;

public interface UserRepository {

    Optional<User> findByEmail(String email);
    Optional<User> findById(Long id);
}
