package com.example.SpringbootSecurity.Service;


import com.example.SpringbootSecurity.Entity.Admin;
import com.example.SpringbootSecurity.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired

    private AdminRepository adminRepository;

    public String saveAdmin(Admin admin){
        adminRepository.save(admin);
        return "admin details saved";
    }
    
}
