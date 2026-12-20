package com.example.training_micro_service.model;

import java.util.ArrayList;
import java.util.List;
import lombok.Data;

@Data
public class TrainerWorkload {
    private String trainerUsername;
    private String trainerFirstName;
    private String trainerLastName;
    private boolean trainerStatus;
    private List<YearSummary> years = new ArrayList<>();
}
