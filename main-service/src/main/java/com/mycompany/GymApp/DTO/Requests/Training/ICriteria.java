package com.mycompany.GymApp.DTO.Requests.Training;

import java.time.LocalDate;

public interface ICriteria {
    String username();
    LocalDate fromDate();
    LocalDate toDate();
}