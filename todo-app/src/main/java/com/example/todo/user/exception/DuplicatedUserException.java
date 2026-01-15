package com.example.todo.user.exception;

import com.example.todo.global.exception.BusinessException;

public class DuplicatedUserException extends BusinessException {
    public DuplicatedUserException(String message) {
        super(message);
    }
}