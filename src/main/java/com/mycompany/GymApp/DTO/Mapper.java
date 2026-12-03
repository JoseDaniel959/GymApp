package com.mycompany.GymApp.DTO;

import com.mycompany.GymApp.model.Training;
import com.mycompany.GymApp.model.TrainingType;
import com.mycompany.GymApp.model.users.Trainee;
import com.mycompany.GymApp.model.users.Trainer;
import com.mycompany.GymApp.model.users.User;

public class Mapper {

    public static TraineeDTO toTraineeDTO(Trainee trainee) {
        return new TraineeDTO(
                trainee.getId(),
                trainee.getUser().getFirstName(),
                trainee.getUser().getLastName(),
                trainee.getUser().getUsername(),
                trainee.getUser().getIsActive(),
                trainee.getDateOfBith(),
                trainee.getAddress());
    }

    public static TrainerDTO toTrainerDTO(Trainer trainer) {
        return new TrainerDTO(
                trainer.getId(),
                trainer.getUser().getFirstName(),
                trainer.getUser().getLastName(),
                trainer.getUser().getUsername(),
                trainer.getUser().getIsActive(),
                trainer.getSpecialization().getId());
    }


    public static UserDTO toUserDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getUsername(),
                user.getIsActive());
    }

    // public static User toUser(UserDTO userDTO){
    // return new User(
    // userDTO.firstName(),
    // userDTO.lastName(),
    // userDTO.username(),
    // userDTO.pass, null)
    // }

    public static TrainingDTO toTrainingDTO(Training training) {
        return new TrainingDTO(
                training.getId(),
                training.getTrainee().getId(),
                training.getTrainer().getId(),
                training.getTrainingName(),
                training.getTrainingType().getId(),
                training.getTrainingDate(),
                training.getTrainingDuration());
    }

    public static TrainingTypeDTO toTrainingTypeDTO(TrainingType trainingType){
        return new TrainingTypeDTO(trainingType.getId(), trainingType.getTrainingTypeName());
    } 

}
