package com.mycompany.GymApp.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@FeignClient(
    name ="training-micro-service",
    path = "/trainingWorkload",
    configuration = WorkloadClientInterceptor.class
)
public interface WorkLoadClient {
    
    @PostMapping
    public ResponseEntity<Void> writeTrainersWorkload(CreateTrainerWorkloadRequestDTO request);

    @GetMapping("/trainingWorkload/{username}")
    public ResponseEntity<Long> getWorkload(
            @PathVariable("username") String username,
            @RequestParam("month") @Min(1) @Max(12) int month,
            @RequestParam("year") @DateTimeFormat(pattern = "yyyy") Integer year

    );
}
