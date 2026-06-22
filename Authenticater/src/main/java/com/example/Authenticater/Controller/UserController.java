package com.example.Authenticater.Controller;

import com.example.Authenticater.DTO.Request.UserRequestDto;
import com.example.Authenticater.DTO.Response.UserResponseDto;
import com.example.Authenticater.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/User")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/add")
    public ResponseEntity<UserResponseDto> addUser(@RequestBody UserRequestDto userRequestDto) {

        UserResponseDto response = userService.addUser(userRequestDto);

        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/get")
    public ResponseEntity<UserResponseDto> getUser(@RequestParam int id){
        UserResponseDto response = userService.getUser(id);
        return ResponseEntity.status(200).body(response);
    }

    @GetMapping("/getByEmail")
    public ResponseEntity<?> getUserByEmailId(@RequestParam String email){
        UserResponseDto response = userService.findByEmailId(email);
        return ResponseEntity.ok(response);
    }

//    @GetMapping("/getProfile")
//    public ResponseEntity<?> getProfile(@RequestHeader ("Authorization") String authHeader, @RequestParam String email){
//        UserResponseDto response = userService.getProfile(authHeader, email);
//        return ResponseEntity.ok(response);
//    }
}
