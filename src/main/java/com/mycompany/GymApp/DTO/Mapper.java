package com.mycompany.GymApp.DTO;

import com.mycompany.GymApp.model.users.Trainee;

public class Mapper {

    public static TraineeDTO toTraineeDTO(Trainee trainee){
        return new TraineeDTO(
            trainee.getId(),
            trainee.getUser().getFirstName(),
            trainee.getUser().getLastName(),
            trainee.getUser().getUsername(),
            trainee.getUser().getIsActive(),
            trainee.getDateOfBith(),
            trainee.getAddress()
            );
    }

    // public static TrainerDTO toTrainerDTO(Trainer trainer){
    //     return new TrainerDTO(
    //         trainer.getFirstName(),
    //         trainer.getLastName(),
    //         trainer.getSpecialization()
    //     );
    // }

    // public static TrainingDTO toTrainingDTO(Training trainig){
    //     return new TrainingDTO(
    //         trainig.getTraineeId(),
    //         trainig.getTrainerid(),
    //         trainig.getTrainerName(),
    //         trainig.getTrainingType(),
    //         trainig.getTrainingDate(),
    //         trainig.getTrainingDuration());
    // }


}
