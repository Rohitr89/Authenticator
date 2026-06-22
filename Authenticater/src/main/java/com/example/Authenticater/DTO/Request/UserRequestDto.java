package com.example.Authenticater.DTO.Request;

import com.example.Authenticater.Enum.Gender;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserRequestDto {
    private String name;

    private int age;

    private Gender gender;

    private String email;

    private String password;
}
