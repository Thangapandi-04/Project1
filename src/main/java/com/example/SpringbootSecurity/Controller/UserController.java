package com.example.SpringbootSecurity.Controller;

import com.example.SpringbootSecurity.Entity.User;
import com.example.SpringbootSecurity.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/user")
@Controller
public class UserController {


    @Autowired
    UserService userService;

    @PostMapping("/save")
    @ResponseBody
    public String save(@RequestBody User user){

        return userService.save(user);
    }

    @ResponseBody
    @GetMapping("/getAll")
    public List<User> getAll(){

        return userService.getAll();
    }
}
