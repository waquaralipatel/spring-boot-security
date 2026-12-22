package com.wap.springbootSecurity.service;

import com.wap.springbootSecurity.model.Users;
import com.wap.springbootSecurity.repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsersService {

    @Autowired
    UsersRepo repo;


    BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    public List<Users> getAllUsers() {
        List<Users> users = repo.findAll();

        return users;
    }

    public Users registerUser(Users users) {
        users.setPassword(encoder.encode(users.getPassword()));
        return repo.save(users);
    }
}
