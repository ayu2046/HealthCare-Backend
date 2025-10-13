package com.cts.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.cts.dto.UserDto;
import com.cts.dto.UserInputDto;
import com.cts.dto.UserLoginDto;
import com.cts.entity.Users;
import com.cts.repository.UsersRepository;
import com.cts.util.MapperUtility;
import com.cts.exception.UsersNotFoundException;
import com.cts.exception.EmailAlreadyExistsException;

@Service
public class UsersServiceImpl implements UsersService {

    private final UsersRepository userRepository;
    private final MapperUtility mapperUtility;
    
    public UsersServiceImpl (UsersRepository userRepository, MapperUtility mapperUtility) {
    	super();
    	this.userRepository=userRepository;
    	this.mapperUtility=mapperUtility;
    }

    @Override
    public UserDto registerUser(UserInputDto userInputDto) {
        if (userRepository.existsByEmailId(userInputDto.getEmailId())) {
            throw new EmailAlreadyExistsException("User already exists with email: " + userInputDto.getEmailId());
        }
        Users user = mapperUtility.convertToEntity(userInputDto);
        user.setStatus(true); // default status on registration
        user.setRegisteredOn(LocalDate.now());
        System.out.println(user);
        user = userRepository.save(user);
        return mapperUtility.convertToDto(user);
    }

    @Override
    public UserDto getUserByEmail(String emailId) {
    	Users user = userRepository.findById(emailId)
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));

        return mapperUtility.convertToDto(user);
    }

    @Override
    public UserDto updateUser(String emailId, Users updatedUser) {
        Users existingUser = userRepository.findById(emailId)
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));

        existingUser.setName(updatedUser.getName());
        existingUser.setPassword(updatedUser.getPassword());
        existingUser.setDateOfBirth(updatedUser.getDateOfBirth());
        existingUser.setGender(updatedUser.getGender());
        existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
        existingUser.setAddress(updatedUser.getAddress());
        existingUser.setAvatar(updatedUser.getAvatar());
        existingUser.setStatus(updatedUser.isStatus());

        existingUser = userRepository.save(existingUser);
        return mapperUtility.convertToDto(existingUser);
    }

    @Override
    public UserDto replaceUser(String emailId, Users updatedUser) {
        Users existingUser = userRepository.findById(emailId)
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));

        updatedUser.setEmailId(emailId); // preserve ID
        updatedUser = userRepository.save(updatedUser);
        return mapperUtility.convertToDto(updatedUser);
    }

    @Override
    public UserDto loginUser(UserLoginDto userLoginDto) {
        Users user = userRepository.findById(userLoginDto.getEmailId())
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + userLoginDto.getEmailId()));

//        if (!userLoginDto.getPassword().equals(password)) {
//            throw new UsersNotFoundException("Invalid password for email: " + emailId);
//        }

        return mapperUtility.convertToDto(user);
    }

    @Override
    public boolean isUserValid(String emailId) {
        Users user = userRepository.findById(emailId)
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));
        return user.isStatus();
    }
}
