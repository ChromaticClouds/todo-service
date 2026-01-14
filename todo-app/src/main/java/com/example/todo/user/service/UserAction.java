package com.example.todo.user.service;

import com.example.todo.global.error.DuplicatedUserException;
import com.example.todo.user.dto.AuthResponse;
import com.example.todo.user.dto.CreateUserRequest;

public interface UserAction {
    AuthResponse register(CreateUserRequest request) throws DuplicatedUserException;
}
