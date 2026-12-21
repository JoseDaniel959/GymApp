package com.mycompany.GymApp.service;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.mycompany.GymApp.DAO.TraineeDao;
import com.mycompany.GymApp.DAO.TrainerDao;
import com.mycompany.GymApp.DAO.TrainingDao;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TrainingDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TraineeTrainingsCriteriaRequestDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TrainerTrainingCriteriaRequestDTO;
import com.mycompany.GymApp.Logger.CrudLogger;
import com.mycompany.GymApp.model.Training;
import com.mycompany.GymApp.model.TrainingType;
import com.mycompany.GymApp.model.users.Trainee;
import com.mycompany.GymApp.model.users.Trainer;

@Service
public class TrainingService {

    private final TrainingDao trainingDao;
    private final TrainerDao trainerDao;
    private final TraineeDao traineeDao;

    private static final CrudLogger logger = CrudLogger.of(TrainingService.class);

    TrainingService(TrainingDao trainingDao, TrainerDao trainerDao, TraineeDao traineeDao) {
        this.trainingDao = trainingDao;
        this.trainerDao = trainerDao;
        this.traineeDao = traineeDao;
    }


    //ask the microservirce for the hours
    @Transactional
    public TrainingDTO addTraining(TrainingDTO trainingRequestDTO) throws Exception {
        Optional<Trainee> traineeOptional = traineeDao.get(trainingRequestDTO.traineeId());
        Optional<Trainer> trainerOptional = trainerDao.get(trainingRequestDTO.trainerId());
        Optional<TrainingType> trainingTypeOptional = trainingDao.getTrainingType(trainingRequestDTO.trainingType());
        if (traineeOptional.isEmpty() || trainerOptional.isEmpty()) {
            throw new Exception("trainee o trainer no existen en la base de datos");
        } else if (trainingTypeOptional.isEmpty()) {
            throw new Exception("TrainingType no existe en la base de datos");
        }
        Training newTraining = new Training(
                traineeOptional.get(),
                trainerOptional.get(),
                trainingRequestDTO.trainingName(),
                trainingTypeOptional.get(),
                trainingRequestDTO.trainingDate(),
                trainingRequestDTO.trainingDuration());

        Training createdTrainig = trainingDao.addTraining(newTraining).get();

        logger.created(createdTrainig.getId());
        return Mapper.toTrainingDTO(createdTrainig);

    }

    @Transactional
    public List<TrainingDTO> getTraineeTrainingByCriteria(TraineeTrainingsCriteriaRequestDTO criteria)
            throws Exception {
        if (criteria == null) {
            throw new Exception("Los criterios no pueden ser nulos");
        }
        if (criteria.username() == null || criteria.username().isBlank()) {
            throw new Exception("username no puede ser nulo ni vacío");
        }
        if (criteria.fromDate() == null) {
            throw new Exception("fromDate no puede ser nulo");
        }
        if (criteria.toDate() == null) {
            throw new Exception("toDate no puede ser nulo");
        }
        if (criteria.trainerUsername() == null || criteria.trainerUsername().isBlank()) {
            throw new Exception("trainerUsername no puede ser nulo ni vacío");
        }
        if (criteria.trainingType() == null) {
            throw new Exception("trainingType no puede ser nulo");
        }
        if (criteria.fromDate().isAfter(criteria.toDate())) {
            throw new Exception("fromDate no puede ser posterior a toDate");
        }

        if (traineeDao.getByUsername(criteria.username()).isEmpty()) {
            throw new Exception("El trainee no existe en la base de datos");
        }

        Optional<List<Training>> trainingList = trainingDao.getTraineeTrainings(
                criteria.username(),
                criteria.fromDate(),
                criteria.toDate(),
                criteria.trainerUsername(),
                criteria.trainingType());

        if (trainingList.isEmpty()) {
            new Exception("No se encontraron trainings con los criterios dados");
        }

        return trainingList
                .get()
                .stream()
                .map(Mapper::toTrainingDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<TrainingDTO> getTrainerTrainingByCriteria(TrainerTrainingCriteriaRequestDTO criteria) throws Exception {
        if (criteria == null) {
            throw new Exception("Los criterios no pueden ser nulos");
        }
        if (criteria.username() == null || criteria.username().isBlank()) {
            throw new Exception("username no puede ser nulo ni vacío");
        }
        if (criteria.fromDate() == null) {
            throw new Exception("fromDate no puede ser nulo");
        }
        if (criteria.toDate() == null) {
            throw new Exception("toDate no puede ser nulo");
        }
        if (criteria.traineeUsername() == null || criteria.traineeUsername().isBlank()) {
            throw new Exception("traineeUsername no puede ser nulo ni vacío");
        }
        if (criteria.fromDate().isAfter(criteria.toDate())) {
            throw new Exception("fromDate no puede ser posterior a toDate");
        }

        if (trainerDao.getByUsername(criteria.username()).isEmpty()) {
            throw new Exception("El trainer no existe en la base de datos");
        }

        Optional<List<Training>> trainingList = trainingDao.getTrainerTrainings(
                criteria.username(),
                criteria.fromDate(),
                criteria.toDate(),
                criteria.traineeUsername());

        if (trainingList.isEmpty()) {
            new Exception("No se encontraron trainings con los criterios dados");
        }



        return trainingList
        .get()
        .stream()
        .map(Mapper::toTrainingDTO)
        .toList();
    }

    @Transactional
    public List<Trainer> getTrainersNotAssignedToTrainee(String traineeUsername) throws Exception {
        if (traineeUsername == null || traineeUsername.isBlank()) {
            throw new Exception("traineeUsername no puede ser nulo ni vacío");
        }

        if (traineeDao.getByUsername(traineeUsername).isEmpty()) {
            throw new Exception("El trainee no existe en la base de datos");
        }

        return trainerDao.getTrainersNotAssignedToTrainee(traineeUsername)
                .orElse(List.of());
    }

    //add Training to microservice
    //Service and endpoint 
}
