package com.mycompany.GymApp.DTO;


public record TrainerDTO(
    Long id,
    String firstName,
    String lastName,
    String username,
    Boolean isActive,
    Long specialization) implements IUserDTO {}

