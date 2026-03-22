package com.devsenior.jorge.httpcode.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message){
        super(message);
    }

    public UserNotFoundException(){
        super("El usuario no fue encontrado");
    }
}
