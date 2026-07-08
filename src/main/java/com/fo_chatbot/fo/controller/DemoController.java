package com.fo_chatbot.fo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping; 

@RestController
@RequestMapping("/api")
public class DemoController {
    @GetMapping("/demo")
    public String demoMethod(HttpServletRequest request) {
        return ("<h1>Welcome, session id = " + request.getSession().getId() + "</h1>");
    }
}
