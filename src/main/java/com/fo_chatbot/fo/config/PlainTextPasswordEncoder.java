package com.fo_chatbot.fo.config;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PlainTextPasswordEncoder implements PasswordEncoder {
    @Override
    public String encode(CharSequence rawPassword) {
        System.out.println(rawPassword);
        return rawPassword.toString();
    }

    @Override
    public boolean matches(CharSequence rawPassword, String storedPassword) {
        System.out.println(rawPassword.toString());
        System.out.println("aa" + storedPassword);

        return rawPassword.toString().equals(storedPassword);
    }
}