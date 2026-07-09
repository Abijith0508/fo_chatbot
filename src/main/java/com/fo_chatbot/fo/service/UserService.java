package com.fo_chatbot.fo.service;

import org.springframework.stereotype.Service;

import com.fo_chatbot.fo.dto.LoginDTO; 
import com.fo_chatbot.fo.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean verify(LoginDTO request){
        return true;
    }
}
