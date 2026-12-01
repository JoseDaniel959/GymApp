package com.mycompany.GymApp.DTO.Requests.Training;

import java.time.LocalDate;

public record TrainingRequestDTO(
        Long traineeId,
        Long trainerId,
        String trainingName,
        Long trainingType,
        LocalDate trainingDate,
        Long trainingDuration) {}
