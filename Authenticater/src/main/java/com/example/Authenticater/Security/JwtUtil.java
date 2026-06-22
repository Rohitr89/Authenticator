package com.example.Authenticater.Security;

import com.example.Authenticater.Exception.InvalidCredentialsException;
import com.example.Authenticater.Model.User;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;


@Component
public class JwtUtil {

    private final Key SECRET_KEY = Keys.hmacShaKeyFor("ThisIsMySecretKeyForAuthenticationWebsiteIWillAddMoreKeywordsAndSome".getBytes());

//    JWT token creation ::
    public String generateToken(User user){
        return Jwts.builder()
                .setSubject(user.getEmailId())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000*60*10))
                .signWith(SECRET_KEY)
                .compact();
    }

    public String extractEmail(String token){
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()// set the secret key you have used to create token
                .parseClaimsJws(token) // decodes the token
                .getBody()// this is to get the body user info is inside the token body(payload)
                .getSubject();// This is to get the subject you have used to create token
    }

    public boolean isTokenExpired(String token){
        Date expiration =  Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build ()
                    .parseClaimsJws(token)
                    .getBody()
                    .getExpiration(); // it returns the expiration date of token

        return expiration.before(new Date());// if the expiration date is before today's date
    }

    public boolean isTokenValid(String token, String email){
        String emailFromToken = extractEmail(token);
        return emailFromToken.equals(email) && !isTokenExpired(token);
    }
}
