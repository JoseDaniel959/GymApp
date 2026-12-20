package com.mycompany.GymApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mycompany.GymApp.DTO.TrainingTypeDTO;
import com.mycompany.GymApp.service.TrainingTypeService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/training-types")
public class TrainingTypeController {

    final TrainingTypeService trainingTypeService;

    TrainingTypeController(TrainingTypeService trainingTypeService) {
        this.trainingTypeService = trainingTypeService;
    }

    @GetMapping
    public List<TrainingTypeDTO> getMethodName() throws Exception {
        return trainingTypeService.getTrainingTypes();

    }

}
