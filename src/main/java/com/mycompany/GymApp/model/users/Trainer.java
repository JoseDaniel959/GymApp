package com.mycompany.GymApp.model.users;

import com.mycompany.GymApp.model.TrainingType;

public class Trainer extends User {
    private TrainingType specialization;

    public Trainer(
        Long userId, String firstName, String lastName, String userName, String password, Boolean isActive, 
            TrainingType specialization) {
        super(userId,firstName, lastName,userName,password, isActive);
        this.specialization = specialization;
    }

 
    public TrainingType getSpecialization() {
        return this.specialization;
    }

    public void setSpecialization(TrainingType specialization) {
        this.specialization = specialization;
    }

}
