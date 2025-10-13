package com.cts.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.UserDto;
import com.cts.dto.UserInputDto;
import com.cts.dto.UserLoginDto;
import com.cts.entity.Users;
import com.cts.service.UsersService;


@RestController
@RequestMapping("/api/v1/user")
public class UsersController {

    private final UsersService userService;
    
    public UsersController (UsersService userService) {
    	super();
    	this.userService=userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserInputDto userInputDto) {
    	UserDto user = userService.registerUser(userInputDto);
        return new ResponseEntity<UserDto>(user, HttpStatus.OK);
    }

    @GetMapping("/{emailId}")
    public ResponseEntity<UserDto> getUserByEmail(@PathVariable String emailId) {
    	UserDto user = userService.getUserByEmail(emailId);
    	return new ResponseEntity<UserDto>(user, HttpStatus.OK);
    }

    @PatchMapping("/{emailId}")
    public ResponseEntity<UserDto> updateUser(@PathVariable String emailId, @RequestBody Users updatedUser) {
    	UserDto user= userService.updateUser(emailId, updatedUser);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PutMapping("/{emailId}")
    public ResponseEntity<UserDto> replaceUser(@PathVariable String emailId, @RequestBody Users updatedUser) {
    	UserDto user = userService.replaceUser(emailId, updatedUser);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<UserDto> loginUser(@RequestBody UserLoginDto userLoginDto) {
    	UserDto user = userService.loginUser(userLoginDto);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @GetMapping("/validate/{emailId}")
    public boolean isUserValid(@PathVariable String emailId) {
        return userService.isUserValid(emailId);
    }
}

