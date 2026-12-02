package com.mycompany.GymApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.GymApp.DTO.TrainingDTO;
import com.mycompany.GymApp.service.TrainingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequestMapping("/trainings")
public class TrainingController {
    @Autowired 
    private TrainingService trainingService;
    
    @PostMapping
    public ResponseEntity<TrainingDTO> addTraining(@RequestBody TrainingDTO trainingDTO) throws Exception {
        return ResponseEntity.ok(trainingService.addTraining(trainingDTO));
    }
    
}
