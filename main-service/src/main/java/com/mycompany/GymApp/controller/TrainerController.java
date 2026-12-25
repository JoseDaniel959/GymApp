package com.mycompany.GymApp.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.GymApp.Client.WorkLoadClient;
import com.mycompany.GymApp.DTO.TrainerDTO;
import com.mycompany.GymApp.service.TrainerService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping(value = "/trainers")
public class TrainerController {

    private final TrainerService trainerService;
    private final WorkLoadClient workLoadClient;

    TrainerController(
            TrainerService trainerService,
            WorkLoadClient workLoadClient) {
        this.trainerService = trainerService;
        this.workLoadClient = workLoadClient;
    }

    @GetMapping("/{username}")
    public ResponseEntity<TrainerDTO> getTrainerById(
            @PathVariable("username") String username) throws Exception {
        return ResponseEntity.ok(trainerService.selectByUsername(username));
    }

    @PostMapping("/register")
    public ResponseEntity<TrainerDTO> trainerRegistration(@Valid @RequestBody TrainerDTO trainerDTO) throws Exception {
        return ResponseEntity.ok(trainerService.create(trainerDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainerDTO> updateTrainee(@PathVariable("id") Long id,
            @Valid @RequestBody TrainerDTO trainerDTO) {
        return ResponseEntity.ok(trainerService.update(id, trainerDTO));
    }

    @GetMapping("/{username}/workload")
    public ResponseEntity<Long> getTrainersWorkload(
            @PathVariable("username") String username,
            @RequestParam("month") @Min(1) @Max(12) int month,
            @RequestParam("year") @DateTimeFormat(pattern = "yyyy") Integer year) {
        return workLoadClient.getWorkload(username, month, year);

    }

}
