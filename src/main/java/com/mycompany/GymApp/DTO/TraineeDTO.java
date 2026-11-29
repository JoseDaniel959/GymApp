package com.mycompany.GymApp.DTO;

import java.time.LocalDate;

public record TraineeDTO(
    Long id,
    String firstName,
    String lastName,
    String username,
    Boolean isActive,
    LocalDate dateOfBirth, 
    String address) implements IUserData {}
