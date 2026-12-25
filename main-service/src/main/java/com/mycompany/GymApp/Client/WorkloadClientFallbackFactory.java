package com.mycompany.GymApp.Client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;


@Component
public class WorkloadClientFallbackFactory implements FallbackFactory<WorkLoadClient> {

    private static final Logger log = LoggerFactory.getLogger(WorkloadClientFallbackFactory.class);

    @Override
    public WorkLoadClient create(Throwable cause) {
        return new WorkLoadClient() {

            @Override
            public ResponseEntity<Void> writeTrainersWorkload(CreateTrainerWorkloadRequestDTO request) {
                log.warn("Workload update skipped ({} {} for {}): {}",
                        request.actionType(), request.trainingDate(),
                        request.trainerUsername(), cause.toString());
                return ResponseEntity.ok().build();
            }

            @Override
            public ResponseEntity<Long> getWorkload(String username, int month, Integer year) {
                log.warn("Workload read skipped (trainer {}, {}/{}): {}",
                        username, month, year, cause.toString());
                return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
            }

        };
    }
}