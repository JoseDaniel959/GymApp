package com.example.training_micro_service.model;

import java.time.Month;

import lombok.Data;

@Data
public class MonthSummary {
    private Month month;
    private Long summaryDuration;
}
