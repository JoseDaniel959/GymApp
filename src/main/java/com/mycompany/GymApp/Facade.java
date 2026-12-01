package com.mycompany.GymApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mycompany.GymApp.service.TraineeService;
import com.mycompany.GymApp.service.TrainerService;
import com.mycompany.GymApp.service.TrainingService;
import com.mycompany.GymApp.service.UserService;

@Component
public class Facade {

    UserService userService;
    TraineeService traineeService;
    TrainerService trainerService;
    TrainingService trainingService;

    @Autowired
    public Facade(
        UserService userService,
        TraineeService traineeService,
        TrainerService trainerService,
        TrainingService trainingService) {
        this.userService = userService;
        this.traineeService = traineeService;
        this.trainerService = trainerService;
        this.trainingService = trainingService;
    }

    public TraineeService getTraineeService() {
        return traineeService;
    }

    public void setTraineeService(TraineeService traineeService) {
        this.traineeService = traineeService;
    }

    public TrainerService getTrainerService() {
        return trainerService;
    }

    public void setTrainerService(TrainerService trainerService) {
        this.trainerService = trainerService;
    }

    public TrainingService getTrainingService() {
        return trainingService;
    }

    public void setTrainingService(TrainingService trainingService) {
        this.trainingService = trainingService;
    }

    public UserService getUserService() {
        return userService;
    }

    public void setUserService(UserService userService) {
        this.userService = userService;
    }


    
}
