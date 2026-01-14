package com.example.todo.user.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.todo.global.entity.BaseTimeEntity;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Document(collection = "users")
@Getter
@NoArgsConstructor
public class User extends BaseTimeEntity {

    @Id
    private String id;

    private String username;
    private String email;
    private String password;

    public static User create(String username, String email, String password) {
        User user = new User();
        user.username = username;
        user.email = email;
        user.password = password;

        return user;
    }
}
