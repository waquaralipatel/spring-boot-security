package com.wap.springbootSecurity.controller;


import com.wap.springbootSecurity.model.Users;
import com.wap.springbootSecurity.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsersController {

    @Autowired
    UsersService userService;

    @GetMapping("/users")
    public List<Users> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("register")
    public Users register(@RequestBody Users user){
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Users user){
        return userService.varify(user);
    }
}
