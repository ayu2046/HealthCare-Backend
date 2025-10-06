package com.cts.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cts.entity.Users;
import com.cts.repository.UsersRepository;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UsersRepository userRepository;

    @Override
    public Users registerUser(Users user) {
        if (userRepository.existsByEmailId(user.getEmailId())) {
            throw new RuntimeException("User already exists with email: " + user.getEmailId());
        }
        user.setStatus(true); // default status on registration
        return userRepository.save(user);
    }
    
    @Override
    public Users getUserByEmail(String emailId) {
        return userRepository.findById(emailId)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + emailId));
    }

    @Override
    public Users updateUser(String emailId, Users updatedUser) {
        Users existingUser = userRepository.findById(emailId)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + emailId));

        // Update fields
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

}
