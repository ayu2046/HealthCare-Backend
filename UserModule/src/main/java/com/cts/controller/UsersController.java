package com.cts.controller;

import com.cts.config.JwtUtil;
import com.cts.entity.Users;
import com.cts.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
public class UsersController {

    private final UsersService userService;

    public UsersController(UsersService userService) {
        this.userService = userService;
    }

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Register a new user
    @PostMapping("/register")
    public Users registerUser(@RequestBody Users user) {
        return userService.registerUser(user);
    }

    // ✅ Login and return JWT token
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Users loginRequest) {
        Users user = userService.loginUser(loginRequest.getEmailId(), loginRequest.getPassword());
        String token = jwtUtil.generateToken(user.getEmailId());
        return ResponseEntity.ok(Map.of("token", token));
    }

    // ✅ Get user by email
    @GetMapping("/{emailId}")
    public Users getUserByEmail(@PathVariable String emailId) {
        return userService.getUserByEmail(emailId);
    }

    // ✅ Update user partially
    @PatchMapping("/{emailId}")
    public Users updateUser(@PathVariable String emailId, @RequestBody Users updatedUser) {
        return userService.updateUser(emailId, updatedUser);
    }

    // ✅ Replace user completely
    @PutMapping("/{emailId}")
    public Users replaceUser(@PathVariable String emailId, @RequestBody Users updatedUser) {
        return userService.replaceUser(emailId, updatedUser);
    }

    // ✅ Validate user status
    @GetMapping("/validate/{emailId}")
    public boolean isUserValid(@PathVariable String emailId) {
        return userService.isUserValid(emailId);
    }
}
