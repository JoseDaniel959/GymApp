package com.mycompany.GymApp.DTO.Requests.User;

import jakarta.validation.constraints.NotNull;

public record ChangeActiveStatusDTO (
    @NotNull(message = "id no puede estar vacío") Long userId,
    @NotNull (message ="newActiveStatus no puede estar vacío")  Boolean newActiveStatus
){ }
