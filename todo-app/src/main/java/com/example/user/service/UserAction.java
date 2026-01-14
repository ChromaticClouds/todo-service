package com.example.user.service;

import com.example.user.dto.AuthResponse;
import com.example.user.dto.CreateUserRequest;

public interface UserAction {
    AuthResponse register(CreateUserRequest request);
}
