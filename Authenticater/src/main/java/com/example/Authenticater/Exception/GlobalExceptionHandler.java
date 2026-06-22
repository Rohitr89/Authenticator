package com.example.Authenticater.Exception;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<?> handleUserNotFound(UserNotFoundException e){
        return ResponseEntity.status(401).body(e.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<?> handleInvalidUserException(InvalidCredentialsException e){
        return ResponseEntity.status(400).body(e.getMessage());
    }

    @ExceptionHandler(EmailNotFoundException.class)
    public ResponseEntity<?> handleEmailNotFoundException(EmailNotFoundException e){
        return ResponseEntity.status(400).body(e.getMessage());
    }

//    Catches anything that we forgot to got
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleAnyException(Exception e){
        return ResponseEntity.badRequest().body(e);
    }
}
