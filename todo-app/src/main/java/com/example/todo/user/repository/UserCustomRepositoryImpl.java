package com.example.todo.user.repository;

public class UserCustomRepositoryImpl implements UserCustomRepository {
    @Override
    public boolean existsByUsername(String username) {
        return false;
    }

    @Override
    public boolean existsByEmail(String email) {
        return false;
    }
}
