package com.mycompany.GymApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.GymApp.DTO.TraineeDTO;
import com.mycompany.GymApp.service.TraineeService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/trainees")
public class TraineeController {

    @Autowired 
    TraineeService traineeService;

    @GetMapping("/{username}")
    public ResponseEntity<TraineeDTO> getTraineeById(
        @PathVariable("username") String username) throws Exception {
        return ResponseEntity.ok(traineeService.selectByUsername(username));
    }

    @PostMapping("/register")
    public ResponseEntity<TraineeDTO> traineeRegistration(@RequestBody TraineeDTO traineeDTO) throws Exception {
        return  ResponseEntity.ok(traineeService.create(traineeDTO));
    }
    
}
