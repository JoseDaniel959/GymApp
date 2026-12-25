package com.example.training_micro_service.Exceptions;

public class TrainerNotFoundException extends RuntimeException {

    public TrainerNotFoundException(String username){
        super("trainer" + username + " not found");
    }
    
}
