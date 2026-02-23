package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.model.User;
import com.jobportal.jobportal.service.UserService;
import org.springframework.web.bind.annotation.*;
import com.jobportal.jobportal.dto.LoginRequest;
import com.jobportal.jobportal.dto.LoginResponse;
import com.jobportal.jobportal.model.User;
import com.jobportal.jobportal.security.JwtUtil;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        User user = userService.loginUser(
                request.getEmail(),
                request.getPassword()
        );

        String token = JwtUtil.generateToken(user.getEmail());

        return new LoginResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name(),
                token
        );
    }
    @GetMapping("/protected/profile")
    public String protectedApi() {
        return "You accessed a protected API";
    }




}