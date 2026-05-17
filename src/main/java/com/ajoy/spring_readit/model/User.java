package com.ajoy.spring_readit.model;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public class User {
    @Id
    private String id;
    @NotNull
    private String userName;

    public User(String userName) {
        this.userName = userName;
    }
}
