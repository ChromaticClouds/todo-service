package com.example.todo.auth.service;

import com.example.todo.auth.dto.AuthResponse;
import com.example.todo.auth.dto.LoginRequest;
import com.example.todo.auth.dto.RegisterRequest;

public interface AuthAction {
    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
