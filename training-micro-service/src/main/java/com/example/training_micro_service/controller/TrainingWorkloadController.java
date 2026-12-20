package com.example.training_micro_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.training_micro_service.DTO.CreateTrainerWorkloadRequestDTO;
import com.example.training_micro_service.service.TrainingWorloadService;

@RestController
@RequestMapping("trainersWorkload/")
public class TrainingWorkloadController {

    private final TrainingWorloadService trainingWorloadService;
    public TrainingWorkloadController(TrainingWorloadService trainingWorloadService){
        this.trainingWorloadService = trainingWorloadService;
    }   

    @PostMapping("create")
    public ResponseEntity writeTrainersWorkload(CreateTrainerWorkloadRequestDTO request){
        
        return ResponseEntity.ok("");
    }
    
}
