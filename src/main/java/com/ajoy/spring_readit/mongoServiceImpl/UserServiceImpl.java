package com.ajoy.spring_readit.mongoServiceImpl;

import com.ajoy.spring_readit.dto.UserRequestDto;
import com.ajoy.spring_readit.dto.UserResponseDto;
import com.ajoy.spring_readit.model.User;
import com.ajoy.spring_readit.repository.UserRepository;
import com.ajoy.spring_readit.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponseDto save(UserRequestDto userRequestDto) {
        return userRepository.insert(new User(userRequestDto.username())).toResponse();
    }
}

