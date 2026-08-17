package com.sapadotapet.exception.authentication;

public class PetNotFoundException extends RuntimeException {
    public PetNotFoundException(String message){
        super(message);
    }
}
