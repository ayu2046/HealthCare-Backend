
package com.cts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Users;
import com.cts.service.UsersService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/users")
public class UsersController {

    @Autowired
    private UsersService userService;

    @PostMapping("/register")
    public Users registerUser(@RequestBody Users user) {
        return userService.registerUser(user);
    }

    @GetMapping("/{emailId}")
    public Users getUserByEmail(@PathVariable String emailId) {
        return userService.getUserByEmail(emailId);
    }

    @PatchMapping("/{emailId}")
    public Users updateUser(@PathVariable String emailId, @RequestBody Users updatedUser) {
        return userService.updateUser(emailId, updatedUser);
    }

    @PutMapping("/{emailId}")
    public Users replaceUser(@PathVariable String emailId, @RequestBody Users updatedUser) {
        return userService.replaceUser(emailId, updatedUser);
    }

    @PostMapping("/login")
    public Users loginUser(@RequestBody Users loginRequest) {
        return userService.loginUser(loginRequest.getEmailId(), loginRequest.getPassword());
    }

    @GetMapping("/validate/{emailId}")
    public boolean isUserValid(@PathVariable String emailId) {
        return userService.isUserValid(emailId);
    }
}

