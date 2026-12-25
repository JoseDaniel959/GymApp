package com.example.training_micro_service.repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.UnaryOperator;
import org.springframework.stereotype.Repository;
import com.example.training_micro_service.model.TrainerSummary;

@Repository
public class TrainingWorkloadRepository {
    private final Map<String, TrainerSummary> storage = new ConcurrentHashMap<>();

    public TrainerSummary update(String username, UnaryOperator<TrainerSummary> updater) {
        return storage.compute(username, (key, existing) -> updater.apply(existing));
    }

    public Optional<TrainerSummary> getTrainingSummary(String username){
        return Optional.ofNullable(storage.get(username));

    }

}
