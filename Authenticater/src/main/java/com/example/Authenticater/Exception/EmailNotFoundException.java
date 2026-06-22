package com.example.Authenticater.Exception;

public class EmailNotFoundException extends RuntimeException{
    public EmailNotFoundException(String msg){
        super(msg);
    }
}
