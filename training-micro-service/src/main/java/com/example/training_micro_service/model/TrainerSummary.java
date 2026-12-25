package com.example.training_micro_service.model;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import com.example.training_micro_service.Exceptions.InsufficientWorkloadException;

import lombok.Data;

@Data
public class TrainerSummary {
    private String trainerUsername;
    private String trainerFirstName;
    private String trainerLastName;
    private boolean trainerStatus;
    private List<YearSummary> years = new ArrayList<>();

    public void addTrainingDuration(LocalDate date, long trainigDuration) {
        int yearToAdd = date.getYear();
        Month monthToAdd = date.getMonth();
        Optional<YearSummary> optionalYearToUpdate = years
                .stream()
                .filter(yearSummary -> yearSummary.getYear() == yearToAdd)
                .findFirst();

        if (optionalYearToUpdate.isEmpty()) {
            YearSummary newYearSummary = new YearSummary();
            MonthSummary monthSummary = new MonthSummary();

            monthSummary.setMonth(monthToAdd);
            monthSummary.setSummaryDuration(trainigDuration);

            newYearSummary.setYear(yearToAdd);
            newYearSummary.getMonths().add(monthSummary);
            years.add(newYearSummary);
        } else {
            YearSummary yeartoUpdate = optionalYearToUpdate.get();
            Optional<MonthSummary> monthToUpdate = yeartoUpdate
                    .getMonths()
                    .stream()
                    .filter(month -> month.getMonth().equals(monthToAdd))
                    .findFirst();
            if (monthToUpdate.isEmpty()) {
                MonthSummary monthSummary = new MonthSummary();
                monthSummary.setMonth(monthToAdd);
                monthSummary.setSummaryDuration(trainigDuration);
                yeartoUpdate.getMonths().add(monthSummary);
            } else {
                MonthSummary monthToUpdateDuration = monthToUpdate.get();
                monthToUpdateDuration.setSummaryDuration(monthToUpdateDuration.getSummaryDuration() + trainigDuration);
            }
        }
    }

    public void removeDuration(LocalDate date, long trainigDurationToRemove) throws InsufficientWorkloadException {
        int yearToRemove = date.getYear();
        Month monthToRemove = date.getMonth();
        Optional<YearSummary> optionalYearToUpdate = years
                .stream()
                .filter(yearSummary -> yearSummary.getYear() == yearToRemove)
                .findFirst();

        if (!optionalYearToUpdate.isEmpty()) {
            YearSummary yearToDeleteDuration = optionalYearToUpdate.get();
            Optional<MonthSummary> optionalMonthDoDeleteDuration = yearToDeleteDuration
                    .getMonths()
                    .stream()
                    .filter(month -> month.getMonth().equals(monthToRemove))
                    .findFirst();

            if (!optionalMonthDoDeleteDuration.isEmpty()) {
                MonthSummary monthToDeleteDuration = optionalMonthDoDeleteDuration.get();
                long current = monthToDeleteDuration.getSummaryDuration();
                if (current < trainigDurationToRemove) {
                    throw new InsufficientWorkloadException(monthToRemove, current, trainigDurationToRemove);
                }
                monthToDeleteDuration
                        .setSummaryDuration(monthToDeleteDuration.getSummaryDuration() - trainigDurationToRemove);
            }
        }

    }


    public long getDuration(int year, Month month){
        Optional<YearSummary> optionalYearSummary = years
        .stream()
        .filter(yearSummary -> yearSummary.getYear() == year)
        .findFirst();

        if(optionalYearSummary.isEmpty()){
            return 0;
        }
        
        YearSummary yearSummaryByYear = optionalYearSummary.get();

        Optional<MonthSummary> optionalMonthByMonth = yearSummaryByYear
        .getMonths()
        .stream()
        .filter(monthSummary -> monthSummary.getMonth() == month)
        .findFirst();

        if(optionalMonthByMonth.isEmpty())
            return 0;

        return optionalMonthByMonth.get().getSummaryDuration();
    }
}
