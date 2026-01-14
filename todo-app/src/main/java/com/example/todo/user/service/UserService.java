package com.example.todo.user.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.todo.global.error.DuplicatedUserException;
import com.example.todo.user.dto.AuthResponse;
import com.example.todo.user.dto.CreateUserRequest;
import com.example.todo.user.entity.User;
import com.example.todo.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserAction {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse register(CreateUserRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicatedUserException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicatedUserException("Email already exists");
        }

        String encodedPassowrd =
            passwordEncoder.encode(request.getPassword());

        User user = User.create(
                request.getUsername(),
                request.getEmail(),
                encodedPassowrd);

        userRepository.save(user);

        return new AuthResponse();
    }
}
