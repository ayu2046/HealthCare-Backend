package com.cts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.cts.UsersModuleApplication;
import com.cts.entity.Users;
import com.cts.service.UsersService;

@RestController
@RequestMapping("/api/users")
public class UsersController {

    private final UsersModuleApplication usersModuleApplication;

    @Autowired
    private UsersService userService;

    UsersController(UsersModuleApplication usersModuleApplication) {
        this.usersModuleApplication = usersModuleApplication;
    }

    @PostMapping("/register")
    public Users registerUser(@RequestBody Users user) {
        return userService.registerUser(user);
    }
    
    @GetMapping("/{emailId}")
    public Users getUserByEmail(@PathVariable String emailId) {
        return userService.getUserByEmail(emailId);
    }
    

}
