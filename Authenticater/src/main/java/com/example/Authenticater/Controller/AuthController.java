package com.example.Authenticater.Controller;

import com.example.Authenticater.DTO.Request.LoginRequestDto;
import com.example.Authenticater.Services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
    @RequestMapping("/login")
    public class AuthController {
        @Autowired
        AuthService authService;

    @PostMapping
    public ResponseEntity<String> signUp(@RequestBody LoginRequestDto loginRequestDto){
        String response =  authService.signUp(loginRequestDto);
        return ResponseEntity.status(200).body(response);
    }
}
