package com.mycompany.GymApp.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TraineeDTO(

    @Positive (message = "El id debe ser mayor que cero")
    Long id,

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size (max = 100, message = "El nombre no puede superar 100 caracteres")
    String firstName,

    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(max = 100, message = "El apellido no puede superar 100 caracteres")
    String lastName,

    @NotBlank 
    @Size(max = 255, message = "El username no puede superar 255 caracteres")
    String username,

    @NotNull(message = "isActive no puede ser nulo")
    Boolean isActive,

    LocalDate dateOfBirth,

    @Size(max = 255, message = "La dirección no puede superar 255 caracteres")
    String address) implements IUserDTO {}