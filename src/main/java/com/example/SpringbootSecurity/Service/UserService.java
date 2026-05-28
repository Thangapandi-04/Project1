package com.example.SpringbootSecurity.Service;


import com.example.SpringbootSecurity.Entity.User;
import com.example.SpringbootSecurity.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class UserService {

    @Autowired

    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String save(User user){

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return " Userdetails saved";
    }



    public List< User> getAll(){
        return userRepository.findAll();
    }
}
