package com.mycompany.GymApp.DTO.Requests.User;

import jakarta.validation.constraints.NotBlank;

public record ChangePasswordRequestDTO(
    @NotBlank(message = "username no puede estar vacío")
    String username,

    @NotBlank(message = "oldPassword no puede estar vacío")
    String oldPassword,

    @NotBlank(message = "newPassword no puede estar vacío")
    String newPassword
){}