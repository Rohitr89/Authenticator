package com.example.Authenticater.Services;

import com.example.Authenticater.DTO.Request.LoginRequestDto;
import com.example.Authenticater.Exception.UserNotFoundException;
import com.example.Authenticater.Model.User;
import com.example.Authenticater.Repository.AuthRepository;
import com.example.Authenticater.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    AuthRepository authRepo;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public String signUp(LoginRequestDto request){
        Optional<User> userOptional = authRepo.findByEmailId(request.getEmail());
        System.out.println("Email value :- " + userOptional);
        System.out.println("Email Value searched :- " + request);
        authRepo.findAll().forEach(user ->
                System.out.println("DB Email: [" + user.getEmailId() + "]")
        );
        User user = userOptional.orElseThrow(
                        () ->
                                new UserNotFoundException(("User not found")));


        if(passwordEncoder.matches(request.getPassword(), user.getPassword())){
            return new JwtUtil().generateToken(user);
        }
        return "Invalid Credentials";
    }
}
