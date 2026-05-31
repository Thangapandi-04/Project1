package com.example.SpringbootSecurity;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

   final static Key KEY = Keys.hmacShaKeyFor("25hgRN3gmZXawjDK1Otny1dHRj4UMlGmdsRNOZT3Hi8zkdaOrRXBhMlXgnIajFS0DBhROP4cbniZCWpTNDTdNt\n\n".getBytes());
   static int ExpireTime = 1000*60*60;
    public static String generateToken(String username,String role){
       return Jwts.builder()
                .signWith(KEY, SignatureAlgorithm.HS512)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+ExpireTime))
                .claim("username",username)
                .claim("role",role) .compact();
    }
    public static Claims getClaims(String token){

      return  Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public static  String getUsername(String token){
        Claims claims = getClaims(token);
        String username =(String) claims.get("username");

        return username;
    }
    public static String getRole(String  token){
        Claims claims = getClaims(token);
        String role =(String) claims.get("role");
        return role;
    }


    public static boolean validateToken(String token) {
        try{
            getClaims(token);
            return true;
        }catch(JwtException e){
            return false;
        }




    }






}
