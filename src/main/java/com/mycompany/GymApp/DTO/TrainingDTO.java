package com.mycompany.GymApp.DTO;

import java.time.LocalDate;

public record TrainingDTO(
        Long id,
        Long traineeId,
        Long trainerId,
        String trainingName,
        Long trainingType,
        LocalDate trainingDate,
        Long trainingDuration) {
}