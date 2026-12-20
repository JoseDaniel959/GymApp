package com.example.training_micro_service.DTO;

import java.time.LocalDate;

enum ActionType{
    ADD,DELETE
} 

public record CreateTrainerWorkloadRequestDTO(
    String trainerUsername,
    String trainerFirstName,
    String trainerLastName,
    boolean IsActive,
    LocalDate trainingDate,
    Long trainingDuration,
    ActionType actionType
) {}
