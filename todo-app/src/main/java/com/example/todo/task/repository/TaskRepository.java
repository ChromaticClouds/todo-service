package com.example.todo.task.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.todo.task.entity.Task;

public interface TaskRepository extends MongoRepository<Task, String> {}
