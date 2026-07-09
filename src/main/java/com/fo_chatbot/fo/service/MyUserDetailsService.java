package com.fo_chatbot.fo.service;
  
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.fo_chatbot.fo.dto.LoginDTO;
import com.fo_chatbot.fo.entity.FoUser;
import com.fo_chatbot.fo.entity.UserPrincipal;
import com.fo_chatbot.fo.repository.UserRepository;

@Service
public class MyUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        Optional<FoUser> user = userRepository.findByUname(username);
        System.out.println("Loading user: " + username);

        if(user.isEmpty()){
            System.out.println("user not found");
            throw new UsernameNotFoundException("user not found: " + username);
        }

        return new UserPrincipal(user.get());
    }

    
}
