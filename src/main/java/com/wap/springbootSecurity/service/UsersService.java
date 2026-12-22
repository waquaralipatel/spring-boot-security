package com.wap.springbootSecurity.service;

import com.wap.springbootSecurity.model.Users;
import com.wap.springbootSecurity.repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsersService {

    @Autowired
    UsersRepo repo;

    @Autowired
    AuthenticationManager authManager;

    @Autowired
     JWTService jwtService;

    BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);


    public List<Users> getAllUsers() {
        List<Users> users = repo.findAll();

        return users;
    }

    public Users registerUser(Users users) {
        users.setPassword(encoder.encode(users.getPassword()));
        return repo.save(users);
    }


    public String varify(Users user) {

        Authentication currentUser = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );

        if(currentUser.isAuthenticated()){
            //JWTstuff, if not needed jwt/jot just return  "success" string
            return jwtService.generateTokenJWT();
        }

        return "Fail";

    }

}
