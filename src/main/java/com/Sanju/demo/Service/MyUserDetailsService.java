package com.Sanju.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Sanju.demo.Model.UserPrinciple;
import com.Sanju.demo.Model.Users;
import com.Sanju.demo.Repository.UserRepo;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user=userRepo.findByName(username);
        if (user==null) {
            System.out.println("User Name not persent in the database__________________________________________________________________________________________________________________________________________________");
            throw new UsernameNotFoundException("User not found _________________________________________________________________________________________________________________________________________________________________");
        }
        return new UserPrinciple(user);
    }

}
