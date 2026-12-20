package com.example.training_micro_service.model;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class YearSummary {
    private Integer Year;
    private List<MonthSummary> months = new ArrayList<>();
}
