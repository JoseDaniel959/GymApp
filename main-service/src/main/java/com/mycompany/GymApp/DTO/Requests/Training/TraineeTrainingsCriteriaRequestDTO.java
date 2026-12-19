package com.mycompany.GymApp.DTO.Requests.Training;

import java.time.LocalDate;

public record TraineeTrainingsCriteriaRequestDTO (
        String username,
        LocalDate fromDate,
        LocalDate toDate,
        String trainerUsername,
        Long trainingType) implements ICriteria { }
