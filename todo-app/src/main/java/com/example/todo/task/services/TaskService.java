package com.example.todo.task.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.todo.task.dto.CreateTaskRequest;
import com.example.todo.task.dto.TaskResponse;
import com.example.todo.task.entities.Task;
import com.example.todo.task.repositories.TaskRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService implements IService {

    private final TaskRepository taskRepository;

    @Override
    public TaskResponse create(CreateTaskRequest request) {
        Task task = Task.from(request);
        Task saved = taskRepository.save(task);
        return TaskResponse.from(saved);
    }

    @Override
    public List<TaskResponse> findAll() {
        return taskRepository.findAll()
                .stream()
                .map(TaskResponse::from)
                .toList();
    }
}
