package com.example.user.service;

import org.springframework.stereotype.Service;

import com.example.user.dto.AuthResponse;
import com.example.user.dto.CreateUserRequest;
import com.example.user.entity.User;
import com.example.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserAction {
    private final UserRepository userRepository;

    @Override
    public AuthResponse register(CreateUserRequest request) {
        validateDuplicatedUsername(request.getUsername());
        validateDuplicatedEmail(request.getEmail());

        User user = User.create(
            request.getUsername(),
            request.getEmail(),
            request.getPassword()
        );

        userRepository.save(user);
    }

    private void validateDuplicatedUsername(String username) {
        if (userRepository.existsByUsername(username)) {
            throw new DuplicateUserException();
        }
    }

    private void validateDuplicatedEmail(String email) {
        if (userRepository.existsByEmail(email)) {
            throw new DuplicatedUserException();
        }
    }
}
