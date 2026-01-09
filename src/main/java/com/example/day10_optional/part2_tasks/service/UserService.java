package com.example.day10_optional.part2_tasks.service;

import com.example.day10_optional.part2_tasks.dto.UserDTO;
import com.example.day10_optional.part2_tasks.exception.CompanyNotFoundException;
import com.example.day10_optional.part2_tasks.exception.UserNotFoundException;
import com.example.day10_optional.part2_tasks.modul.User;
import com.example.day10_optional.part2_tasks.repository.CompanyRepository;
import com.example.day10_optional.part2_tasks.repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;

    public UserService(UserRepository userRepository, CompanyRepository companyRepository) {
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
    }

    // 🔹 Task 2 — Fail fast
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }

    // 🔹 Task 3 + 4 — Business rule + DTO mapping
    public UserDTO getActiveUserDTO(String email) {
        return userRepository.findByEmail(email)
                .filter(User::isActive)
                .map(UserDTO::from)
                .orElseThrow(() -> new UserNotFoundException(email));
    }

    // 🔹 Task 5 — Multiple repository calls (flatMap)
    public String getUserCompanyName(Long userId) {
        return userRepository.findById(userId)
                .map(User::getCompanyId)
                .flatMap(companyRepository::findCompanyNameById)
                .orElseThrow(CompanyNotFoundException::new);
    }
}
