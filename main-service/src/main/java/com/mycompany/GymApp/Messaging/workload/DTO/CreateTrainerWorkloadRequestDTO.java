package com.mycompany.GymApp.Messaging.workload.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public record CreateTrainerWorkloadRequestDTO(
    @NotBlank(message = "trainerUsername must not be blank") 
    String trainerUsername,
   
    @NotBlank(message = "trainerFirstName must not be blank") 
    String trainerFirstName,
    
    @NotBlank(message = "trainerLastName must not be blank")
    String trainerLastName,
    
    @NotNull(message = "isActive must not be null") 
    Boolean isActive,
    
    @NotNull(message = "trainingDate must not be null") 
    LocalDate trainingDate,
    
    @NotNull(message = "trainingDuration must not be null")
    @Positive(message = "trainingDuration must be positive") 
    Long trainingDuration,
    
    @NotNull(message = "actionType must not be null") 
    ActionType actionType
) {}


