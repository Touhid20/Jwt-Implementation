package com.yotube.jwt.controller;

import com.yotube.jwt.entity.User;

import com.yotube.jwt.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostConstruct
    public void initRolesAndUser(){
        userService.initRolesAndUser();
    }

    @PostMapping("/createUser")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/forAdmin")
    @PreAuthorize("hasRole('admin')")
    public String forAdmin(){
        return "This URL is only accessible for admin";
    }

    @GetMapping("/forUser")
    @PreAuthorize("hasRole('user')")
    public String forUser(){
        return "This URL is only accessible for user";
    }
}
