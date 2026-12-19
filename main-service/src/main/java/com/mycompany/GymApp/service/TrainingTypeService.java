package com.mycompany.GymApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.mycompany.GymApp.DAO.TrainingTypeDAO;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TrainingTypeDTO;
import com.mycompany.GymApp.model.TrainingType;

import jakarta.transaction.Transactional;

@Service 
public class TrainingTypeService {
    
    private final TrainingTypeDAO trainingTypeDAO;

    TrainingTypeService(TrainingTypeDAO trainingTypeDAO) {
        this.trainingTypeDAO = trainingTypeDAO;
    }

    @Transactional 
    public List<TrainingTypeDTO> getTrainingTypes() throws Exception{
        Optional<List<TrainingType>> optionalTrainingTypes = trainingTypeDAO.getAll();
        if(optionalTrainingTypes.isEmpty()){
            throw new Exception("No se encontraron trainingTypes");
        }

        return optionalTrainingTypes
        .get()
        .stream()
        .map(Mapper::toTrainingTypeDTO)
        .toList();
    }
}
