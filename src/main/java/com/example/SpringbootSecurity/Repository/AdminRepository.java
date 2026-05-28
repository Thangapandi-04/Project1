package com.example.SpringbootSecurity.Repository;

import com.example.SpringbootSecurity.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin,Integer> {
}
