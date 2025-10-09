package com.cts.service;

import com.cts.entity.Users;

public interface UsersService {
    Users registerUser(Users user);
    Users getUserByEmail(String emailId);
    Users updateUser(String emailId, Users updatedUser);
    
    Users replaceUser(String emailId, Users updatedUser);
    
    

    
    Users loginUser(String emailId, String password);
    
    boolean isUserValid(String emailId);


}
