package com.ajoy.spring_readit.service;

import com.ajoy.spring_readit.dto.PostRequestDto;
import com.ajoy.spring_readit.dto.PostResponseDto;

public interface PostService {
    PostResponseDto addPost(PostRequestDto postRequestDto);
}