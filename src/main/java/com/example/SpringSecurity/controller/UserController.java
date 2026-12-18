package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.model.Users;
import com.example.SpringSecurity.service.UserService;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    public UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping("/admin/add-user")
    public void addUser(@RequestBody Users users){
        userService.add(users);
    }
    @GetMapping("/user/demo")
    public String users(){
        return "User page viewed";
    }

    @GetMapping("/user/view-profile")
    public Users profile(@AuthenticationPrincipal UserDetails user){
        System.out.println(user.getUsername());
        return userService.profile(user.getUsername());
    }

    @PostMapping("/login")
    public String login(@RequestBody Users users){
        return userService.verify(users);
    }
}
