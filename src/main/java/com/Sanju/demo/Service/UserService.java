package com.Sanju.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Sanju.demo.Model.Users;
import com.Sanju.demo.Repository.UserRepo;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public Users registerUser(Users user){
        return userRepo.save(user);
    }
}
