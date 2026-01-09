package com.example.day10_optional.mini_project.service;

import com.example.day10_optional.mini_project.dto.UserDTO;
import com.example.day10_optional.mini_project.exception.InvalidEmailException;
import com.example.day10_optional.mini_project.exception.UserNotFoundException;
import com.example.day10_optional.mini_project.model.User;
import com.example.day10_optional.mini_project.repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(UserDTO::toDTO)
                .orElseThrow(() -> new InvalidEmailException(email));
    }

    public UserDTO getActiveUserDTO(String email) {
        return userRepository.findByEmail(email)
                .filter(User::isActive)
                .map(UserDTO::toDTO)
                .orElseThrow(() -> new UserNotFoundException());
    }

    public UserDTO getUserById(Long id) {
        return userRepository.findById(id)
                .map(UserDTO::toDTO)
                .orElseThrow(() -> new UserNotFoundException());
    }
}
