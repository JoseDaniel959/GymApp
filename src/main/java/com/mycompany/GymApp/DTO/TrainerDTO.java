package com.mycompany.GymApp.DTO;

import com.mycompany.GymApp.model.TrainingType;

public record TrainerDTO(
    Long id,
    String firstName,
    String lastName,
    String username,
    Boolean isActive,
    String specialization) implements IUserDTO {}

