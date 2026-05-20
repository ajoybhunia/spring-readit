package com.ajoy.spring_readit.repository;

import com.ajoy.spring_readit.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PostRepository extends MongoRepository<Post, String> {
}
