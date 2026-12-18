package com.example.SpringSecurity.service;

import com.example.SpringSecurity.model.Users;
import com.example.SpringSecurity.repo.UserDetailsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    public UserDetailsRepo repo;
    public BCryptPasswordEncoder bCrypt=new BCryptPasswordEncoder(12);
    @Autowired
    public AuthenticationManager authManager;

    @Autowired
    public JWTService jwtService;

    public UserService(UserDetailsRepo repo){
        this.repo=repo;
    }
    public void add(Users users) {
        users.setPassword(bCrypt.encode(users.getPassword()));
        repo.save(users);
    }

    public String verify(Users users) {
        Authentication authentication=
                authManager.authenticate(new UsernamePasswordAuthenticationToken(users.getUserName(),users.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtService.generateToken(users.getUserName());
        }
        return "Fail";
    }

    public Users profile(String name) {
        return repo.getByUserName(name);
    }
}
