package com.mycompany.GymApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mycompany.GymApp.DAO.TrainingDao;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TrainingDTO;
import com.mycompany.GymApp.Logger.CrudLogger;
import com.mycompany.GymApp.model.Training;

@Service
public class TrainingService implements IService<TrainingDTO> {

    @Autowired
    private TrainingDao trainingDao;

    private static final CrudLogger logger = CrudLogger.of(TrainingService.class);

  
    @Override
    public void delete(Long id) {
        try {
            trainingDao.delete(id);
            logger.deleted(id);
        } catch (Exception e) {
            logger.exceptionMessage(e);

        }
    }

    public TrainingDao getTrainingDao() {
        return trainingDao;
    }

    public void setTrainingDao(TrainingDao trainingDao) {
        this.trainingDao = trainingDao;
    }

    @Override
    public TrainingDTO select(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'select'");
    }

    @Override
    public void create(TrainingDTO object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public TrainingDTO update(Long id, TrainingDTO object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public TrainingDTO selectByUsername(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selectByUsername'");
    }



}
