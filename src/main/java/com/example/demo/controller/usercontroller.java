package com.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
public class usercontroller {
    @GetMapping("/welcome")
    public String Display(@RequestParam String username ,@RequestParam int age) {
        user u=new user();
        u.setUsername(username);
        u.setAge(age);

        if(u.getAge()>=18){
            return "u r eligible";
        }
        else {
            return "sorry";
        }
        

    }
    

}
