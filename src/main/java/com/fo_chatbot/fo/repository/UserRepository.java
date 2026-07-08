package com.fo_chatbot.fo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fo_chatbot.fo.entity.FoUser;

public interface UserRepository extends JpaRepository<FoUser, Long> {

    Optional<FoUser> findByUname(String uname);
}
