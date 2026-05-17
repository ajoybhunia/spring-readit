package com.ajoy.spring_readit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("user/")
public class UserController {
    @GetMapping("/")
    public ResponseEntity<String> foo() {
        return new ResponseEntity<>("welcome", HttpStatus.OK);
    }
}
