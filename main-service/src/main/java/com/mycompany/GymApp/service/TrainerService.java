package com.mycompany.GymApp.service;

import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.mycompany.GymApp.DAO.TrainerDao;
import com.mycompany.GymApp.DAO.TrainingTypeDAO;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TrainerDTO;
import com.mycompany.GymApp.Logger.CrudLogger;
import com.mycompany.GymApp.Utils.PasswordGenerator;
import com.mycompany.GymApp.model.TrainingType;
import com.mycompany.GymApp.model.users.Trainer;
import com.mycompany.GymApp.model.users.User;

@Service
public class TrainerService {

    private final TrainerDao trainerDao;
    private final TrainingTypeDAO trainingTypeDao;

    private static final CrudLogger logger = CrudLogger.of(TrainerService.class);

    TrainerService(TrainerDao trainerDao, TrainingTypeDAO trainingTypeDao) {
        this.trainerDao = trainerDao;
        this.trainingTypeDao = trainingTypeDao;
    }

    @Transactional(readOnly = true)
    public TrainerDTO selectByUsername(String username) {
        Optional<Trainer> traineeOptional = trainerDao.getByUsername(username);

        if (traineeOptional.isEmpty()) {
            System.out.println("ESTOY VACÍO");
        }

        Trainer selectedTrainer = traineeOptional.get();
        System.out.println("me seleccionaron " + selectedTrainer);
        logger.selected(selectedTrainer.getId());

        return Mapper.toTrainerDTO(traineeOptional.get());
    }

    @Transactional
    public TrainerDTO create(TrainerDTO trainerDTO) {

        TrainingType specialization = trainingTypeDao.findById(trainerDTO.specialization())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Training type not found: " + trainerDTO.specialization()));

        String traineeUserName = trainerDTO.firstName() + "." + trainerDTO.lastName();
        if (trainerDao.getByUsername(traineeUserName).isPresent()) {
            traineeUserName = traineeUserName + trainerDao.getTotalOfUser();
        }
        User newUser = new User(
                trainerDTO.firstName(),
                trainerDTO.lastName(),
                traineeUserName,
                PasswordGenerator.generatePassword(10),
                false);

        Trainer newTrainer = new Trainer(specialization, newUser);
        Trainer createTrainer = trainerDao.save(newTrainer);

        logger.created(createTrainer.getId());

        return Mapper.toTrainerDTO(createTrainer);
    }

    @Transactional
    public TrainerDTO logIn(String username, String password) throws Exception {
        Optional<Trainer> trainerOptional = trainerDao.getByUsername(username);

        if (trainerOptional.isEmpty()) {
            throw new Exception("Usuario o Contraseña Incorrecto");
        } else if (!trainerOptional.get().getUser().getPassword().equals(password)) {
            throw new Exception("Usuario o Contraseña Incorrecto");
        }

        return Mapper.toTrainerDTO(trainerOptional.get());

    }

    @Transactional
    public TrainerDTO update(Long id, TrainerDTO trainerDTO) {
        Trainer trainer = trainerDao.get(id)
                .orElseThrow(() -> new IllegalArgumentException("Trainer not found: " + trainerDTO.id()));

        TrainingType specialization = trainingTypeDao.findById(trainerDTO.specialization())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Training type not found: " + trainerDTO.specialization()));

        User user = trainer.getUser();
        user.setFirstName(trainerDTO.firstName());
        user.setLastName(trainerDTO.lastName());
        trainer.setSpecialization(specialization);

        return Mapper.toTrainerDTO(trainer);
    }

}
