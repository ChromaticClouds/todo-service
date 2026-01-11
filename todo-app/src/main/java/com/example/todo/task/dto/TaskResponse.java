package com.example.todo.task.dto;

import java.time.LocalDate;

import com.example.todo.task.entities.Task;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TaskResponse {

    private final String id;
    private final String name;
    private final String description;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private final String category;
    private final boolean completed;

    public static TaskResponse from(Task task) {
        return new TaskResponse(
            task.getId(),
            task.getName(),
            task.getDescription(),
            task.getStartDate(),
            task.getEndDate(),
            task.getCategory(),
            task.isCompleted()
        );
    }
}
