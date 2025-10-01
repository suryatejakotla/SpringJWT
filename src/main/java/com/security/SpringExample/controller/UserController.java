package com.security.SpringExample.controller;

import com.security.SpringExample.model.Users;
import com.security.SpringExample.repo.UserRepo;
import com.security.SpringExample.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepo userRepo;

    @PostMapping("/register")
    public Users register(@RequestBody  Users user) {

    return userService.register(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody  Users user) {

            return userService.verify(user);
    }
}
