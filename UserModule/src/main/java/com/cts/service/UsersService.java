package com.cts.service;

import com.cts.entity.Users;

public interface UsersService {
    Users registerUser(Users user);
    Users getUserByEmail(String emailId);
    Users updateUser(String emailId, Users updatedUser);

}
