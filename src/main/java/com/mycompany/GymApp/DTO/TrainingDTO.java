package com.mycompany.GymApp.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public record TrainingDTO(
        Long id,
        
        @NotNull (message= "traineeId no puede ser nulo")
        Long traineeId,
        
        @NotNull (message= "trainerId no puede ser nulo")
        Long trainerId,

        @NotNull (message= "trainingName no puede ser nulo")
        String trainingName,

        @NotNull (message= "trainingType no puede ser nulo")
        Long trainingType,

        @NotNull (message= "trainingDate no puede ser nulo")
        LocalDate trainingDate,

        @NotNull (message= "trainingDuration no puede ser nulo")
        Long trainingDuration) {
}