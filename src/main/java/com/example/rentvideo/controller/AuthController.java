package com.example.rentvideo.controller;

import com.example.rentvideo.dto.RegisterRequest;
import com.example.rentvideo.entity.User;
import com.example.rentvideo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }
}