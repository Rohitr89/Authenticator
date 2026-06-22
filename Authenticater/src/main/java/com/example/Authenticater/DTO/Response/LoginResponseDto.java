package com.example.Authenticater.DTO.Response;

import com.example.Authenticater.Enum.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LoginResponseDto {
    private int id;

    private String name;

    private int age;

    private String email;

    private Gender gender;
}
