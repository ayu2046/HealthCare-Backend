package com.cts.controller;

<<<<<<< HEAD
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Users;
=======
import com.cts.config.JwtUtil;
import com.cts.dto.TokenValidationResponse;
import com.cts.dto.UserDto;
import com.cts.dto.UserInputDto;
import com.cts.dto.UserLoginDto;
>>>>>>> 112c40227ef83b3e76e6618881abd59a506ff70e
import com.cts.service.UsersService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

<<<<<<< HEAD

=======
import java.util.Map;
>>>>>>> 112c40227ef83b3e76e6618881abd59a506ff70e

@RestController
@RequestMapping("/api/v1/user")
public class UsersController {

    private final UsersService userService;
    private final JwtUtil jwtUtil;

    public UsersController(UsersService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    // ✅ Register a new user
    @PostMapping("/register")
    public UserDto registerUser(@RequestBody UserInputDto user) {
        return userService.registerUser(user);
    }

    // ✅ Login and return JWT token
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody UserLoginDto loginRequest) {
        UserDto user = userService.loginUser(loginRequest);
        String token = jwtUtil.generateToken(user.getEmailId());
        return ResponseEntity.ok(Map.of("token", token));
    }

    // ✅ Get user by email
    @GetMapping("/{emailId}")
    public UserDto getUserByEmail(@PathVariable String emailId) {
        return userService.getUserByEmail(emailId);
    }

    //Token validation
    @GetMapping("/validate-token")
    public ResponseEntity<TokenValidationResponse> validateToken(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.ok(new TokenValidationResponse(false, null, null));
        }

        String token = authHeader.substring(7);
        if (!jwtUtil.validateToken(token)) {
            return ResponseEntity.ok(new TokenValidationResponse(false, null, null));
        }

        String email = jwtUtil.extractEmail(token);
        UserDto userDto = userService.getUserByEmail(email);
        if (userDto == null) {
            return ResponseEntity.ok(new TokenValidationResponse(false, null, null));
        }

        return ResponseEntity.ok(new TokenValidationResponse(true, userDto.getEmailId(), userDto.getUserRole()));
    }

    
    // ✅ Update user partially
    @PatchMapping("/{emailId}")
    public UserDto updateUser(@PathVariable String emailId, @RequestBody UserInputDto updatedUser) {
        return userService.updateUser(emailId, updatedUser);
    }

    // ✅ Replace user completely
    @PutMapping("/{emailId}")
    public UserDto replaceUser(@PathVariable String emailId, @RequestBody UserInputDto updatedUser) {
        return userService.replaceUser(emailId, updatedUser);
    }

    // ✅ Validate user status
    @GetMapping("/validate/{emailId}")
    public boolean isUserValid(@PathVariable String emailId) {
        return userService.isUserValid(emailId);
    }
}
