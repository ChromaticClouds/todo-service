package com.example.todo.task.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.example.todo.global.response.ApiResponse;
import com.example.todo.task.dto.CreateTaskRequest;
import com.example.todo.task.dto.TaskResponse;
import com.example.todo.task.services.TaskService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/task")
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TaskResponse>>> getTasks() {
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Request submitted >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        List<TaskResponse> taskList = taskService.findAll();

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(
                        "Loaded todo-list successfully",
                        taskList));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> postTask(@RequestBody @Valid CreateTaskRequest body) {
        taskService.create(body);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(
                        "Todo is created successfully"));
    }
}
