package com.example.user.repository;

public interface UserCustomRepository {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
