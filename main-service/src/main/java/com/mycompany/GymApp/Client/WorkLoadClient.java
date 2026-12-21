package com.mycompany.GymApp.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name ="training-micro-service", path = "/trainingWorkload")
public interface WorkLoadClient {
    
    @PostMapping
    public ResponseEntity<Void> writeTrainersWorkload(CreateTrainerWorkloadRequestDTO request);
}
