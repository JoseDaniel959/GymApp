package com.mycompany.GymApp.service;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

import com.mycompany.GymApp.Client.ActionType;
import com.mycompany.GymApp.Client.CreateTrainerWorkloadRequestDTO;
import com.mycompany.GymApp.Client.WorkLoadClient;
import com.mycompany.GymApp.DAO.TraineeDao;
import com.mycompany.GymApp.DAO.TrainerDao;
import com.mycompany.GymApp.DAO.TrainingDao;
import com.mycompany.GymApp.DAO.UserDao;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TrainingDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TraineeTrainingsCriteriaRequestDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TrainerTrainingCriteriaRequestDTO;
import com.mycompany.GymApp.Logger.CrudLogger;
import com.mycompany.GymApp.model.Training;
import com.mycompany.GymApp.model.TrainingType;
import com.mycompany.GymApp.model.users.Trainee;
import com.mycompany.GymApp.model.users.Trainer;
import com.mycompany.GymApp.model.users.User;

@Service
public class TrainingService {

    private final TrainingDao trainingDao;
    private final TrainerDao trainerDao;
    private final TraineeDao traineeDao;
    private final WorkLoadClient workLoadClient;
    private static final CrudLogger logger = CrudLogger.of(TrainingService.class);

    TrainingService(
            TrainingDao trainingDao,
            TrainerDao trainerDao,
            TraineeDao traineeDao,
            WorkLoadClient workLoadClient,
            UserDao userDao) {
        this.trainingDao = trainingDao;
        this.trainerDao = trainerDao;
        this.traineeDao = traineeDao;
        this.workLoadClient = workLoadClient;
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

        Trainer trainer = trainerOptional.get();

        Training newTraining = new Training(
                traineeOptional.get(),
                trainer,
                trainingRequestDTO.trainingName(),
                trainingTypeOptional.get(),
                trainingRequestDTO.trainingDate(),
                trainingRequestDTO.trainingDuration());

        User trainerUser = trainer.getUser();

        CreateTrainerWorkloadRequestDTO workloadClientRequest = new CreateTrainerWorkloadRequestDTO(
                trainerUser.getUsername(),
                trainerUser.getFirstName(),
                trainerUser.getLastName(),
                trainerUser.getIsActive(),
                trainingRequestDTO.trainingDate(),
                trainingRequestDTO.trainingDuration(),
                ActionType.ADD);

                System.out.println("workload " + workloadClientRequest);
        Training createdTrainig = trainingDao.addTraining(newTraining);
        workLoadClient.writeTrainersWorkload(workloadClientRequest);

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

    @Transactional
    public void deleteTraining(long id) throws Exception {
        Optional<Training> trainingToRemove = trainingDao.findById(id);
        if (trainingToRemove.isEmpty()) {
            throw new Exception("training not found");
        }

        Training trainigToRemove = trainingToRemove.get();
        Trainer trainer = trainigToRemove.getTrainer();
        User trainerUser = trainer.getUser();
        CreateTrainerWorkloadRequestDTO workloadClientRequest = new CreateTrainerWorkloadRequestDTO(
                trainerUser.getUsername(),
                trainerUser.getFirstName(),
                trainerUser.getLastName(),
                trainerUser.getIsActive(),
                trainigToRemove.getTrainingDate(),
                trainigToRemove.getTrainingDuration(),
                ActionType.DELETE);
        
        trainingDao.delete(trainigToRemove);
        workLoadClient.writeTrainersWorkload(workloadClientRequest);

    }

}
