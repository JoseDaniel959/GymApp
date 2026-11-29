package com.mycompany.GymApp.DTO;

public record UserDTO (
    Long id, String firstName, String lastName, String username, Boolean isActive
    ) implements  IUserData{
}