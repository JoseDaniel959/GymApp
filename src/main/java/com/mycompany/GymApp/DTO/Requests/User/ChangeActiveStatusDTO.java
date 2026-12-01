package com.mycompany.GymApp.DTO.Requests.User;

public record ChangeActiveStatusDTO (
    Long userId,
    Boolean newActiveStatus
){ }
