package com.example.training_micro_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.training_micro_service.DTO.CreateTrainerWorkloadRequestDTO;
import com.example.training_micro_service.service.TrainingWorloadService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/trainingWorkload")
public class TrainingWorkloadController {

    private final TrainingWorloadService trainingWorloadService;
    public TrainingWorkloadController(TrainingWorloadService trainingWorloadService){
        this.trainingWorloadService = trainingWorloadService;
    }   

    @GetMapping("{username}")
    public String getTrainerWorkload(@RequestParam String param, @PathVariable String username) {
        return new String();
    }
    
    
    @PostMapping
    public ResponseEntity<Void> writeTrainersWorkload(CreateTrainerWorkloadRequestDTO request){
        trainingWorloadService.updateTrainersWorkload(request);
        return ResponseEntity.ok().build();
    }


    
}
