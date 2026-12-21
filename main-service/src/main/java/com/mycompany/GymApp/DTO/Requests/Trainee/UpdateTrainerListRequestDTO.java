package com.mycompany.GymApp.DTO.Requests.Trainee;

import java.util.List;

public record UpdateTrainerListRequestDTO(
    String username,
    List<Long> newTrainerslist ) {

}
