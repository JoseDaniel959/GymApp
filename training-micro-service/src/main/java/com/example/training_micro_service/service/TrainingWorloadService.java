package com.example.training_micro_service.service;

import org.springframework.stereotype.Service;

import com.example.training_micro_service.DTO.CreateTrainerWorkloadRequestDTO;
import com.example.training_micro_service.repository.TrainingWorkloadRepository;

@Service
public class TrainingWorloadService {
    private final TrainingWorkloadRepository trainingWorkloadRepository;

    public TrainingWorloadService(TrainingWorkloadRepository trainingWorkloadRepository){
        this.trainingWorkloadRepository = trainingWorkloadRepository;
    }
    public void updateTrainersWorkload(CreateTrainerWorkloadRequestDTO request){

    }
}
