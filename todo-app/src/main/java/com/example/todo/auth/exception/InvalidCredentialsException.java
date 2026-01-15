package com.example.todo.auth.exception;

import com.example.todo.global.exception.BusinessException;

public class InvalidCredentialsException extends BusinessException {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}

