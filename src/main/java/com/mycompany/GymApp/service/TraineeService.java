package com.mycompany.GymApp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mycompany.GymApp.DAO.IDao;
import com.mycompany.GymApp.DAO.TraineeDao;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TraineeDTO;
import com.mycompany.GymApp.Logger.CrudLogger;
import com.mycompany.GymApp.model.users.Trainee;

@Service
public class TraineeService implements IService<TraineeDTO> {

    @Autowired
    private IDao<Trainee> traineeDao;

    private static final CrudLogger logger = CrudLogger.of(TraineeService.class);


    @Override
    public TraineeDTO select(Long id) {
        return Mapper.toTraineeDTO(traineeDao.get(id));
    }

    @Override
    public void create(TraineeDTO object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public TraineeDTO update(Long id, TraineeDTO object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

     
    // public TraineeDao getTraineeDao() {
    //     return traineeDao;
    // }

    public void setTraineeDao(TraineeDao traineeDao) {
        this.traineeDao = traineeDao;
    }

    @Override
    @Transactional (readOnly = true)
    public TraineeDTO selectByUsername(String username) {
        Optional<Trainee> traineeOptional = traineeDao.getByUsername(username);

        if(traineeOptional.isEmpty()){
            System.out.println("ESTOY VACÍO");
        }

        return Mapper.toTraineeDTO(traineeOptional.get());
    }
}
