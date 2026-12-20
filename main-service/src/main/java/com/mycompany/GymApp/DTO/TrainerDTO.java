package com.mycompany.GymApp.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TrainerDTO(

    Long id,   // puede ser nulo, sin validación

    @NotBlank (message = "El nombre no puede estar vacío")
    @Size (max = 100, message = "El nombre no puede superar 100 caracteres")
    String firstName,

    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(max = 100, message = "El apellido no puede superar 100 caracteres")
    String lastName,

    @NotBlank(message = "El username no puede estar vacío")
    @Size(max = 255, message = "El username no puede superar 255 caracteres")
    String username,

    @NotNull(message = "isActive no puede ser nulo")
    Boolean isActive,

    @NotNull(message = "La especialización no puede ser nula")
    @Positive (message = "La especialización debe ser un id mayor que cero")
    Long specialization) implements IUserDTO {}