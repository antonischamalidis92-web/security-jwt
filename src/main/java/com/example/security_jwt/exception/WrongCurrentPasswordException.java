package com.example.security_jwt.exception;

public class WrongCurrentPasswordException extends RuntimeException{
    public WrongCurrentPasswordException(String message) {
        super(message);
    }
}
