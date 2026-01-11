package com.example.todo.task.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.todo.task.entities.Task;

public interface TaskRepository extends MongoRepository<Task, String> {}
