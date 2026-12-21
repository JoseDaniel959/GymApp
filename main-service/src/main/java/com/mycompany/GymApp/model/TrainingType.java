package com.mycompany.GymApp.model;

import java.util.ArrayList;
import java.util.List;

import com.mycompany.GymApp.model.users.Trainer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class TrainingType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name =  "trainig_type_name", nullable = false, unique = true)
    private String trainingTypeName;

    @OneToMany(mappedBy = "specialization")
    private List<Trainer> trainer = new ArrayList<>();

    @OneToMany(mappedBy = "trainingType")
    private List<Training> training = new ArrayList<>();;

    protected TrainingType(){}

    public TrainingType(String trainingTypeName){
        this.trainingTypeName = trainingTypeName;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTrainingTypeName() {
        return trainingTypeName;
    }

    public void setTrainingTypeName(String trainingTypeName) {
        this.trainingTypeName = trainingTypeName;
    }

    public List<Trainer> getTrainer() {
        return trainer;
    }

    public void setTrainer(List<Trainer> trainer) {
        this.trainer = trainer;
    }

    public List<Training> getTraining() {
        return training;
    }

    public void setTraining(List<Training> training) {
        this.training = training;
    }

    
    
}