package com.example.todo.task.services;

import java.util.List;

import com.example.todo.task.dto.CreateTaskRequest;
import com.example.todo.task.dto.TaskResponse;

public interface IService {
    TaskResponse create(CreateTaskRequest request);

    List<TaskResponse> findAll();
}
