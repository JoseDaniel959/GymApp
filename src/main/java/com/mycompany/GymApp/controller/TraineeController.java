package com.mycompany.GymApp.controller;

import com.mycompany.GymApp.service.TrainerService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.GymApp.DTO.TraineeDTO;
import com.mycompany.GymApp.service.TraineeService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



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
    public ResponseEntity<TraineeDTO> traineeRegistration(@Valid @RequestBody TraineeDTO traineeDTO) throws Exception {
        return  ResponseEntity.ok(traineeService.create(traineeDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TraineeDTO> updateTrainee(@PathVariable("id") Long id, @Valid @RequestBody TraineeDTO traineeDTO) {
        return ResponseEntity.ok(traineeService.update(id,traineeDTO));
    }

    @DeleteMapping ("/{username}")
    public ResponseEntity<Void> deleteTrainee(@PathVariable("username") String username) throws Exception{
        traineeService.deleteByUsername(username);
        return new ResponseEntity<Void>(HttpStatusCode.valueOf(200));
    }
    
}
