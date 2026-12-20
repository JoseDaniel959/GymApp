package com.example.Exceptions;

public class TrainerNotFoundException extends RuntimeException {

    public TrainerNotFoundException(String username){
        super("trainer" + username + " not found");
    }
    
}
