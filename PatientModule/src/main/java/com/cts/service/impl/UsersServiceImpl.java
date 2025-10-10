package com.cts.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.entity.Users;
import com.cts.repository.UsersRepository;
import com.cts.service.UsersService;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UsersRepository usersRepo;

    @Override
    public Users registerUser(Users user) {
        return usersRepo.save(user);
    }

    @Override
    public Users getUserByEmail(String emailId) {
        return usersRepo.findById(emailId).orElse(null);
    }

    @Override
    public Users updateUser(String emailId, Users updatedUser) {
        Users existingUser = usersRepo.findById(emailId).orElse(null);
        if (existingUser == null) return null;

        updatedUser.setEmailId(emailId);
        return usersRepo.save(updatedUser);
    }
}
