package com.cts.service;

import com.cts.dto.UserDto;
import com.cts.dto.UserInputDto;
import com.cts.dto.UserLoginDto;
import com.cts.entity.Users;

public interface UsersService {
	public UserDto registerUser(UserInputDto userInputDto);
	UserDto loginUser(UserLoginDto userLoginDto);
    boolean isUserValid(String emailId);
	UserDto replaceUser(String emailId, Users updatedUser);
	UserDto updateUser(String emailId, Users updatedUser);
	UserDto getUserByEmail(String emailId);
}
