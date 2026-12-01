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
}