package com.example.SpringbootSecurity;

import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;


@Component
public class JwtFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        //validate token from request

        String token = request.getHeader("Authorization");
        System.out.println("token: " + token);
        token = token.substring(7);
//
        if(JwtUtil.validateToken(token)){

            String username=JwtUtil.getUsername(token);
            String role=JwtUtil.getRole(token);

           List<SimpleGrantedAuthority> roles= List.of(new SimpleGrantedAuthority("ROLE_"+role));

            Authentication authentication =new UsernamePasswordAuthenticationToken(username,null,roles);
           SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        else{
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
        }

        filterChain.doFilter(request, response);
    }
}
