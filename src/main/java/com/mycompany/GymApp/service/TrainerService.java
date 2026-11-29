package com.mycompany.GymApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mycompany.GymApp.DAO.TrainerDao;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TrainerDTO;
import com.mycompany.GymApp.Logger.CrudLogger;
import com.mycompany.GymApp.Utils.PasswordGenerator;
import com.mycompany.GymApp.model.users.Trainer;
import com.mycompany.GymApp.model.users.User;

@Service
public class TrainerService implements IService<TrainerDTO> {

    @Autowired
    private TrainerDao trainerDao;

    private static final CrudLogger logger = CrudLogger.of(TrainerService.class);

    public TrainerDao getTrainerDao() {
        return trainerDao;
    }

    public void setTrainerDao(TrainerDao trainerDao) {
        this.trainerDao = trainerDao;
    }

    @Override
    public TrainerDTO select(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'select'");
    }

    @Override
    public void create(TrainerDTO object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public TrainerDTO update(Long id, TrainerDTO object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public TrainerDTO selectByUsername(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'selectByUsername'");
    }


}
