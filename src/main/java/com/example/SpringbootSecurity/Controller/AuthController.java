package com.example.SpringbootSecurity.Controller;


import com.example.SpringbootSecurity.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;
    @PostMapping("/signin")
    @ResponseBody
    public String login(@RequestParam String username,@RequestParam String password) {

//        String token="HHHSKJGIHSNN";

        //Username+password-->validate <--register <-- DB
        //if valid response send as token format to client
        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username,password));
        if(authentication.isAuthenticated()){

           Collection<? extends GrantedAuthority> authorities= authentication.getAuthorities();

            //granted authority to string

           String role= authorities.stream()
                    .map(a->a.getAuthority())
                            .findFirst().get();

         return   JwtUtil.generateToken(username,role);
        }
        return "invalid username or password";
    }
}
