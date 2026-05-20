package com.ajoy.spring_readit.model;

import com.ajoy.spring_readit.dto.PostRequestDto;
import com.ajoy.spring_readit.dto.PostResponseDto;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "posts")
public class Post {
    @Id
    private String id;
    @NotNull
    private final String title;
    private final String body;

    public Post(String title, String body) {
        this.title = title;
        this.body = body;
    }

    public PostResponseDto toResponse() {
        return new PostResponseDto(id, title, body);
    }
}
