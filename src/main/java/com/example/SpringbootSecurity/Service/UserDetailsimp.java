package com.example.SpringbootSecurity.Service;

import com.example.SpringbootSecurity.Entity.User;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class UserDetailsimp implements UserDetails{

    User existuser;

    public  UserDetailsimp(User user){
        this.existuser=user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

//        return List.of(()->"ROLE_"+existuser.getRole());

        //checking role is print or not for 403-forbidden error

        String role = "ROLE_"+existuser.getRole();
        System.out.println("User role: " + role);
        return List.of(new SimpleGrantedAuthority(role));

    }

    @Override
    public @Nullable String getPassword() {
        return existuser.getPassword();
    }

    @Override
    public String getUsername() {
        return existuser.getUsername();
    }
}
