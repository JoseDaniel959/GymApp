package com.mycompany.GymApp;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mycompany.GymApp.DTO.TraineeDTO;
import com.mycompany.GymApp.model.users.Trainee;
import com.mycompany.GymApp.service.IService;
import com.mycompany.GymApp.service.TrainerService;
import com.mycompany.GymApp.service.TrainingService;

@Component 
public class Facade {
    IService<TraineeDTO> traineeService;
    TrainerService trainerService;
    TrainingService trainingService;
    
    @Autowired 
    public Facade(IService<TraineeDTO> traineeService, TrainerService trainerService, TrainingService trainingService) {
        this.traineeService = traineeService;
        this.trainerService = trainerService;
        this.trainingService = trainingService;
    }

    public IService<TraineeDTO> getTraineeService() {
        return traineeService;
    }

    public void setTraineeService(IService<TraineeDTO> traineeService) {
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

    
}
