package com.mycompany.GymApp.DTO.Requests.Training;

import java.time.LocalDate;

public record TrainerTrainingCriteriaRequestDTO(
        String username,
        LocalDate fromDate,
        LocalDate toDate,
        String traineeUsername) implements ICriteria {
}