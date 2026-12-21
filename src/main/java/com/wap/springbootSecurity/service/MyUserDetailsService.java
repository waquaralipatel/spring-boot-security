package com.wap.springbootSecurity.service;

import com.wap.springbootSecurity.model.Users;
import com.wap.springbootSecurity.repo.UsersRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UsersRepo repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user=repo.findByUsername(username);
        if(user==null){
            System.out.print("User Not Found.......!!!");
            throw new UsernameNotFoundException(username);
        }

        return new UserPrincipals(user);
    }
}
