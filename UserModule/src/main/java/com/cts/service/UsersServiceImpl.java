package com.cts.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cts.entity.Users;
import com.cts.repository.UsersRepository;
import com.cts.exception.UsersNotFoundException;
import com.cts.exception.EmailAlreadyExistsException;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UsersRepository userRepository;

    @Override
    public Users registerUser(Users user) {
        if (userRepository.existsByEmailId(user.getEmailId())) {
            throw new EmailAlreadyExistsException("User already exists with email: " + user.getEmailId());
        }
        user.setStatus(true); // default status on registration
        return userRepository.save(user);
    }

    @Override
    public Users getUserByEmail(String emailId) {
        return userRepository.findById(emailId)
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));
    }

    @Override
    public Users updateUser(String emailId, Users updatedUser) {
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

        return userRepository.save(existingUser);
    }

    @Override
    public Users replaceUser(String emailId, Users updatedUser) {
        Users existingUser = userRepository.findById(emailId)
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));

        updatedUser.setEmailId(emailId); // preserve ID
        return userRepository.save(updatedUser);
    }

    @Override
    public Users loginUser(String emailId, String password) {
        Users user = userRepository.findById(emailId)
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));

        if (!user.getPassword().equals(password)) {
            throw new UsersNotFoundException("Invalid password for email: " + emailId);
        }

        return user;
    }

    @Override
    public boolean isUserValid(String emailId) {
        Users user = userRepository.findById(emailId)
            .orElseThrow(() -> new UsersNotFoundException("User not found with email: " + emailId));
        return user.isStatus();
    }
}
