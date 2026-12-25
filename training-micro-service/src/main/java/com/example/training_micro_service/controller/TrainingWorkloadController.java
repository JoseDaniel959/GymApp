package com.example.training_micro_service.controller;

import java.time.Month;
import java.time.Year;
import java.time.YearMonth;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.training_micro_service.DTO.CreateTrainerWorkloadRequestDTO;
import com.example.training_micro_service.service.TrainingWorloadService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/trainingWorkload")
public class TrainingWorkloadController {

    private final TrainingWorloadService trainingWorloadService;

    public TrainingWorkloadController(TrainingWorloadService trainingWorloadService) {
        this.trainingWorloadService = trainingWorloadService;
    }

    @GetMapping("/trainingWorkload/{username}")
    public ResponseEntity<Long> getWorkload(
            @PathVariable("username") String username,
            @RequestParam("month") @Min(1) @Max(12) int month,
            @RequestParam("year") @DateTimeFormat(pattern = "yyyy") Integer year

    ) {
        return ResponseEntity.ok().body(trainingWorloadService.getMonthlyDuration(username, year, Month.of(month)));
    }

    @PostMapping
    public ResponseEntity<Void> writeTrainersWorkload(@RequestBody CreateTrainerWorkloadRequestDTO request) {
        trainingWorloadService.updateTrainersWorkload(request);
        return ResponseEntity.ok().build();
    }

}
