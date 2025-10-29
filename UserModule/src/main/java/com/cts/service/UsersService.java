package com.cts.service;

import com.cts.dto.UserDto;
import com.cts.dto.UserInputDto;
import com.cts.dto.UserLoginDto;

public interface UsersService {

    // Register a new user
    UserDto registerUser(UserInputDto userInputDto);

    // Authenticate user and return user details
    UserDto loginUser(UserLoginDto userLoginDto);

    // Check if user is active
    boolean isUserValid(String emailId);

    // Replace user completely
    UserDto replaceUser(String emailId, UserInputDto updatedUser);

    // Update user partially
    UserDto updateUser(String emailId, UserInputDto updatedUser);

    // Get user by email
    UserDto getUserByEmail(String emailId);
}
