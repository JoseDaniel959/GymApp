package com.mycompany.GymApp.DTO.Requests.User;

public record ChangePasswordRequestDTO(
    String username,
    String oldPasssord,
    String newPassword
){}