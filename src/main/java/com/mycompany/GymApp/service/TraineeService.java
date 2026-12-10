package com.mycompany.GymApp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mycompany.GymApp.DAO.TraineeDao;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TraineeDTO;
import com.mycompany.GymApp.Logger.CrudLogger;
import com.mycompany.GymApp.Utils.PasswordGenerator;
import com.mycompany.GymApp.model.users.Trainee;
import com.mycompany.GymApp.model.users.User;

@Service
public class TraineeService {

    @Autowired
    private TraineeDao traineeDao;

    private static final CrudLogger logger = CrudLogger.of(TraineeService.class);

    @Transactional(readOnly = true)
    public TraineeDTO selectByUsername(String username) throws Exception {
        Optional<Trainee> traineeOptional = traineeDao.getByUsername(username);

        if (traineeOptional.isEmpty()) {
            throw new Exception("Usuario no existe");
        }
        Trainee traineeCreated = traineeOptional.get();

        logger.selected(traineeCreated.getId());

        return Mapper.toTraineeDTO(traineeCreated);
    }

    @Transactional
    public TraineeDTO create(TraineeDTO traineeDTO) {

        String traineeUserName = traineeDTO.firstName() + "." + traineeDTO.lastName();
        if (traineeDao.getByUsername(traineeUserName).isPresent()) {
            traineeUserName = traineeUserName + traineeDao.getTotalOfUser();
        }
        User newUser = new User(
                traineeDTO.firstName(),
                traineeDTO.lastName(),
                traineeUserName,
                PasswordGenerator.generatePassword(10),
                false);

        Trainee newTraine = new Trainee(
                traineeDTO.dateOfBirth(),
                traineeDTO.address(),
                newUser);

        Trainee newTrainee = traineeDao.save(newTraine);

        logger.created(newTraine.getId());

        return Mapper.toTraineeDTO(newTrainee);
    }

    @Transactional
    public TraineeDTO logIn(String username, String password) throws Exception {
        Optional<Trainee> traineeOptional = traineeDao.getByUsername(username);

        if (traineeOptional.isEmpty()) {
            throw new Exception("Usuario o Contraseña Incorrecto");
        } else if (!traineeOptional.get().getUser().getPassword().equals(password)) {
            throw new Exception("Usuario o Contraseña Incorrecto");
        }

        return Mapper.toTraineeDTO(traineeOptional.get());

    }

    @Transactional
    public void deleteByUsername(String username) throws Exception {
        Optional<Trainee> traineeOptional = traineeDao.getByUsername(username);

        if (traineeOptional.isEmpty()) {
            throw new Exception("Usuario no existe");
        }

        traineeDao.delete(username);
        logger.deleted(traineeOptional.get().getId());
    }

    public void setTraineeDao(TraineeDao traineeDao) {
        this.traineeDao = traineeDao;
    }

    @Transactional
    public TraineeDTO update(Long id, TraineeDTO traineeDTO) {
        Trainee trainee = traineeDao.get(traineeDTO.id())
                .orElseThrow(() -> new IllegalArgumentException("Trainee not found: " + traineeDTO.id()));

        User user = trainee.getUser();
        user.setFirstName(traineeDTO.firstName());
        user.setLastName(traineeDTO.lastName());
        trainee.setAddress(traineeDTO.address());
        trainee.setDateOfBirth(traineeDTO.dateOfBirth());

        return Mapper.toTraineeDTO(trainee);
    }

}
