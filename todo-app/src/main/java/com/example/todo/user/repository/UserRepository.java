package com.example.todo.user.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.todo.user.entity.User;

public interface UserRepository extends MongoRepository<User, String>, UserCustomRepository {}
