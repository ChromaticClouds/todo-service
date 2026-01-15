package com.example.todo.user.repository;

import java.util.Optional;

import com.example.todo.user.entity.User;

public interface UserCustomRepository {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    Optional<User> findByUsername(String username);
}
