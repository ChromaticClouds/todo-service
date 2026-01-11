package com.example.todo.task.entities;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.todo.task.dto.CreateTaskRequest;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Document(collection = "tasks")
@Getter
@NoArgsConstructor
public class Task {

    @Id
    private String id;

    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String category;
    private boolean completed;

    public static Task from(CreateTaskRequest request) {
        Task task = new Task();
        task.name = request.getName();
        task.description = request.getDescription();
        task.startDate = request.getStartDate();
        task.endDate = request.getEndDate();
        task.category = request.getCategory();
        task.completed = false;
        return task;
    }
}
