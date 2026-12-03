package com.mycompany.GymApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.GymApp.DTO.TrainingTypeDTO;
import com.mycompany.GymApp.service.TrainingService;
import com.mycompany.GymApp.service.TrainingTypeService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;


@RestController 
@RequestMapping("/training-types")
public class TrainingTypeController {

    @Autowired 
    TrainingTypeService trainingTypeService;

    @GetMapping
    public List<TrainingTypeDTO> getMethodName() throws Exception {
        return trainingTypeService.getTrainingTypes();
        
    }
    
    
}
