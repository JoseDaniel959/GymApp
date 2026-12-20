package com.example.training_micro_service.repository;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;
import com.example.training_micro_service.model.TrainerWorkload;

@Repository
public class TrainingWorkloadRepository {
    private final Map<String, TrainerWorkload> storage = new ConcurrentHashMap<>();


}
