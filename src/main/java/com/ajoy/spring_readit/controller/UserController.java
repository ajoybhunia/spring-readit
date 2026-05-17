package com.ajoy.spring_readit.controller;

import com.ajoy.spring_readit.dto.UserRequestDto;
import com.ajoy.spring_readit.dto.UserResponseDto;
import com.ajoy.spring_readit.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("user/")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(@RequestBody UserRequestDto userRequestDto) {
        UserResponseDto currentUser = userService.save(userRequestDto);

        return new ResponseEntity<>(currentUser, HttpStatus.OK);
    }
}
