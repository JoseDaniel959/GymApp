package com.mycompany.GymApp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.GymApp.Client.WorkLoadClient;
import com.mycompany.GymApp.DTO.TrainingDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TraineeTrainingsCriteriaRequestDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TrainerTrainingCriteriaRequestDTO;
import com.mycompany.GymApp.service.TrainingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/trainings")
public class TrainingController {
    private final TrainingService trainingService;
    TrainingController(
        TrainingService trainingService,
        WorkLoadClient workloadClient
    ) {
        this.trainingService = trainingService;
    }

    @PostMapping
    public ResponseEntity<TrainingDTO> addTraining(@RequestBody @Valid TrainingDTO trainingDTO) throws Exception {
        return ResponseEntity.ok(trainingService.addTraining(trainingDTO));
    }

    @GetMapping("/trainee")
    public ResponseEntity<List<TrainingDTO>> getTraineeTrainings(
            @RequestBody TraineeTrainingsCriteriaRequestDTO criteria) throws Exception {
        return ResponseEntity.ok(trainingService.getTraineeTrainingByCriteria(criteria));
    }

    @GetMapping("/trainer")
    public ResponseEntity<List<TrainingDTO>> getTrainerTrainings(
            @RequestBody TrainerTrainingCriteriaRequestDTO criteria) throws Exception {
        return ResponseEntity.ok(trainingService.getTrainerTrainingByCriteria(criteria));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrainingById(@PathVariable("id") long id) throws Exception{
        this.trainingService.deleteTraining(id);
        return ResponseEntity.ok().build();
    }
}
