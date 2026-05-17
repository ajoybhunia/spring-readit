package com.ajoy.spring_readit.model;

import com.ajoy.spring_readit.dto.UserResponseDto;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
public class User {
    @Id
    private String id;
    @NotNull
    private final String username;

    public User(String username) {
        this.username = username;
    }

    public UserResponseDto toResponse() {
        return new UserResponseDto(id, username);
    }
}
