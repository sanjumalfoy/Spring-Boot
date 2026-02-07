package com.Sanju.demo.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.Sanju.demo.Model.Users;
import com.Sanju.demo.Service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    /* Body:
    {
    "id": 2,
    "name": "sharma",
    "password": "4545"
    }

    Authorisation:(Basic Auth)
    username: sanju
    password: 123 */


    @PostMapping("/register")
    public Users register(@RequestBody Users user) { 
        user.setPassword(encoder.encode(user.getPassword()));
        return userService.registerUser(user);
    }

    @PostMapping("/login")
    public String userLogin(@RequestBody Users user) {
        // System.out.println(user);
        return userService.verifyUser(user);
    }
    

}
