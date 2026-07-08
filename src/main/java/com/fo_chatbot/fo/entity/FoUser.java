package com.fo_chatbot.fo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "fo_users")
public class FoUser {

    @Id
    private Long id;

    @Column(name = "uname")
    private String uname;

    @Column(name = "fname")
    private String fname;

    @Column(name = "password")
    private String password;

    @Column(name = "email")
    private String email;

    @Column(name = "phone")
    private String phone;

    @Column(name = "permission")
    private Integer permission;

    @Column(name = "hashed")
    private Boolean hashed;

}
