package com.example.training_micro_service.Exceptions;

import java.time.Month;

public class InsufficientWorkloadException extends RuntimeException{
    
    public InsufficientWorkloadException(
        Month monthToRemove,
        long current,
        long trainigDurationToRemove){
        super("Can not remove in " + monthToRemove.getValue() +  "the value" + trainigDurationToRemove + "because current time is " + current);
    }
    
}
