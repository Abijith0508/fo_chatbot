package com.fo_chatbot.fo.controller;

import java.nio.file.attribute.UserPrincipal;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fo_chatbot.fo.dto.LoginDTO; 
import com.fo_chatbot.fo.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService service; 

    @PostMapping("/login") 
    public LoginDTO loginUser(@RequestBody LoginDTO req){
        System.out.println(req);
        service.verify(req);
        return req;
    }
}

