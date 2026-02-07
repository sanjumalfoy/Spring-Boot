package com.Sanju.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.Sanju.demo.Model.Users;
import com.Sanju.demo.Repository.UserRepo;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JWTService jwtService;

    public Users registerUser(Users user){
        return userRepo.save(user);
    }

    // Starting place where the token is generated for user once login is done. generateToken() to generate the JWT token
    public String verifyUser(Users user) {
        Authentication authentication=
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getName(), user.getPassword()));

        if(authentication.isAuthenticated()){
            return jwtService.generateToken(user.getName());
        }
        return "fail";
    }
}
