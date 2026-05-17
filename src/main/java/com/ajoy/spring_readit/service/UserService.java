package com.ajoy.spring_readit.service;

import com.ajoy.spring_readit.dto.UserRequestDto;
import com.ajoy.spring_readit.dto.UserResponseDto;

public interface UserService {
    UserResponseDto save(UserRequestDto userRequestDto);
}
