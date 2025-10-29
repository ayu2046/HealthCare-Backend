package com.cts.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.cts.dto.UserDto;
import com.cts.dto.UserInputDto;
import com.cts.dto.UserLoginDto;
import com.cts.entity.Users;
import com.cts.repository.UsersRepository;
import com.cts.exception.UsersNotFoundException;
import com.cts.exception.EmailAlreadyExistsException;
import com.cts.util.MapperUtility;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UsersRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private MapperUtility mapperUtility;

    @Override
    public UserDto registerUser(UserInputDto userInputDto) {
        if (userRepository.existsByEmailId(userInputDto.getEmailId())) {
            throw new EmailAlreadyExistsException("User already exists with email: " + userInputDto.getEmailId());
        }

        Users user = mapperUtility.convertToEntity(userInputDto);
        // Always encode password on registration
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus(true); // default status
        user = userRepository.save(user);

        return mapperUtility.convertToDto(user);
    }

    @Override
    public UserDto loginUser(UserLoginDto loginDto) {
        Users user = userRepository.findById(loginDto.getEmailId())
                .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + loginDto.getEmailId()));

        // Match raw password with encoded password
        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new UsersNotFoundException("Invalid password for email: " + loginDto.getEmailId());
        }

        return mapperUtility.convertToDto(user);
    }

    @Override
    public boolean isUserValid(String emailId) {
        Users user = userRepository.findById(emailId)
                .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));
        return user.isStatus();
    }

    @Override
    public UserDto getUserByEmail(String emailId) {
        Users user = userRepository.findById(emailId)
                .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));
        return mapperUtility.convertToDto(user);
    }

    @Override
    public UserDto updateUser(String emailId, UserInputDto updatedDto) {
        Users existingUser = userRepository.findById(emailId)
                .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));

        Users updatedUser = mapperUtility.convertToEntity(updatedDto);

        existingUser.setName(updatedUser.getName());
        // Only encode and update password if provided
        if (updatedDto.getPassword() != null && !updatedDto.getPassword().isBlank()) {
            existingUser.setPassword(passwordEncoder.encode(updatedDto.getPassword()));
        }
        existingUser.setDateOfBirth(updatedUser.getDateOfBirth());
        existingUser.setGender(updatedUser.getGender());
        existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
        existingUser.setAddress(updatedUser.getAddress());
        existingUser.setAvatar(updatedUser.getAvatar());
        existingUser.setUserRole(updatedUser.getUserRole());
        existingUser.setStatus(updatedUser.isStatus());

        existingUser = userRepository.save(existingUser);
        return mapperUtility.convertToDto(existingUser);
    }

    @Override
    public UserDto replaceUser(String emailId, UserInputDto updatedDto) {
        userRepository.findById(emailId)
                .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));

        Users updatedUser = mapperUtility.convertToEntity(updatedDto);
        updatedUser.setEmailId(emailId);
        // Always encode password on replace
        updatedUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        updatedUser = userRepository.save(updatedUser);

        return mapperUtility.convertToDto(updatedUser);
    }
}
