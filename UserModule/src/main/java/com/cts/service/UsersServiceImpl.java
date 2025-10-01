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
}
