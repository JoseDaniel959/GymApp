package com.mycompany.GymApp.DTO.Requests.User;

import jakarta.validation.constraints.NotBlank;

public record LogInRequestDTO(
    @NotBlank(message = "username no puede estar vacío")  String username,
    @NotBlank(message = "password no puede estar vacío") String password) {}
 