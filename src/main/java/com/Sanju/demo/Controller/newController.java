package com.Sanju.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;



@RestController
public class newController {

    /*
    Authorisation:(Basic Auth)
    username: sanju
    password: 123 
    */
    @GetMapping("/")
    public String hello(HttpServletRequest request) {
        return "Welcome Sanju ";
    }
    
}
