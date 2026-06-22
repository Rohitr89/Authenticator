package com.example.Authenticater.Exception;

public class UserNotFoundException extends RuntimeException{
    public  UserNotFoundException(String msg){
    super(msg);
    }
}
