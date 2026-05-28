package com.example.SpringbootSecurity.Controller;


import com.example.SpringbootSecurity.Entity.Admin;
import com.example.SpringbootSecurity.Entity.User;
import com.example.SpringbootSecurity.Service.AdminService;
import com.example.SpringbootSecurity.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/admin")
public class AdminController {

@Autowired
    private AdminService adminservice;

@PostMapping("/save")
@ResponseBody
public String saveAdmin(@RequestParam Admin admin){
    return adminservice.saveAdmin(admin);
}

@PostMapping("/homepage")
public String home(){
    return "home";
}



}
