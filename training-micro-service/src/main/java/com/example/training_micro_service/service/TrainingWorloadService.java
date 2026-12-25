package com.example.training_micro_service.service;

import java.time.Month;

import org.springframework.stereotype.Service;

import com.example.training_micro_service.DTO.ActionType;
import com.example.training_micro_service.DTO.CreateTrainerWorkloadRequestDTO;
import com.example.training_micro_service.Exceptions.TrainerNotFoundException;
import com.example.training_micro_service.model.TrainerSummary;
import com.example.training_micro_service.repository.TrainingWorkloadRepository;

@Service
public class TrainingWorloadService {
    private final TrainingWorkloadRepository trainingWorkloadRepository;

    public TrainingWorloadService(TrainingWorkloadRepository trainingWorkloadRepository) {
        this.trainingWorkloadRepository = trainingWorkloadRepository;
    }

    public void updateTrainersWorkload(CreateTrainerWorkloadRequestDTO request) {
        trainingWorkloadRepository.update(request.trainerUsername(), trainerSummaryInMap -> {
            TrainerSummary summary = (trainerSummaryInMap == null) ? new TrainerSummary() : trainerSummaryInMap;

            if (trainerSummaryInMap == null && request.actionType() == ActionType.DELETE)
                throw new TrainerNotFoundException(request.trainerUsername());

            if (request.actionType() == ActionType.ADD)
                summary.addTrainingDuration(request.trainingDate(), request.trainingDuration());
            if (request.actionType() == ActionType.DELETE)
                summary.removeDuration(request.trainingDate(), request.trainingDuration());
            summary.setTrainerUsername(request.trainerUsername());
            summary.setTrainerFirstName(request.trainerFirstName());
            summary.setTrainerLastName(request.trainerLastName());
            summary.setTrainerStatus(request.isActive());

            return summary;

        });

    }

    public long getMonthlyDuration(String username, int year, Month month) {
        TrainerSummary summary = trainingWorkloadRepository.getTrainingSummary(username)
                .orElseThrow(() -> new TrainerNotFoundException(username));
        return summary.getDuration(year, month);
    }
}
