package com.example.Authenticater.Services;

import com.example.Authenticater.DTO.Request.UserRequestDto;
import com.example.Authenticater.DTO.Response.UserResponseDto;
import com.example.Authenticater.Exception.EmailNotFoundException;
import com.example.Authenticater.Exception.UserNotFoundException;
import com.example.Authenticater.Model.User;
import com.example.Authenticater.Repository.UserRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepo;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

        public UserResponseDto addUser(UserRequestDto userRequestDto){
            User user = new User();
            user.setName(userRequestDto.getName());
            user.setAge(userRequestDto.getAge());
            user.setGender(userRequestDto.getGender());
            user.setEmailId(userRequestDto.getEmail());
            user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));//passsword is encoded

            User savedUser = userRepo.save(user);// User saved in DB

            return new UserResponseDto(
                    savedUser.getId(),
                    savedUser.getName(),
                    savedUser.getAge(),
                    savedUser.getEmailId(),
                    savedUser.getGender()
            );
        }

        public UserResponseDto getUser(int id)
        {
            try{
                User user = userRepo.findById(id);

                UserResponseDto response = new UserResponseDto();

                response.setId(user.getId());
                response.setName(user.getName());
                response.setAge(user.getAge());
                response.setEmail(user.getEmailId());
                response.setGender(user.getGender());

                return response;
            }catch(UserNotFoundException e){
                throw new UserNotFoundException("No User Exist with given id");
            }
        }

    public UserResponseDto findByEmailId(String email) {
        if(email == null || email.isBlank()){
            throw new EmailNotFoundException("Email is not found:" + email);
        }
        User user = userRepo.findByEmailId(email)
                .orElseThrow(
                        () ->new UserNotFoundException("User Doesn't Exist with the given Email id :- " + email)
                );

        UserResponseDto response = new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getAge(),
                user.getEmailId(),
                user.getGender()
        );

        return response;
    }

//    public UserResponseDto getProfile(String token, String email){
//
//    }
}
