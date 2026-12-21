package com.mycompany.GymApp.DAO;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

import com.mycompany.GymApp.model.Training;
import com.mycompany.GymApp.model.TrainingType;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Component
public class TrainingDao {

  @PersistenceContext
  private EntityManager entityManager;

  public Optional<TrainingType> getTrainingType(Long id) {
    return Optional.ofNullable(entityManager.find(TrainingType.class, id));
  }

  public Training addTraining(Training newTrainig) {
    entityManager.persist(newTrainig);
    return newTrainig;

  }

  public Optional<List<Training>> getTraineeTrainings(
      String traineeUsername,
      LocalDate fromDate,
      LocalDate toDate,
      String trainerUsername,
      Long trainingTypeId) {
    List<Training> result = entityManager.createQuery("""
        SELECT t FROM Training t
        INNER JOIN t.trainee te
        INNER JOIN te.user traineeUser
        INNER JOIN t.trainer tr
        INNER JOIN tr.user trainerUser
        WHERE traineeUser.username = :traineeUsername
          AND t.trainingDate >= :fromDate
          AND t.trainingDate <= :toDate
          AND trainerUser.username = :trainerUsername
          AND t.trainingType.id = :trainingTypeId
        ORDER BY t.trainingDate DESC
        """, Training.class)
        .setParameter("traineeUsername", traineeUsername)
        .setParameter("fromDate", fromDate)
        .setParameter("toDate", toDate)
        .setParameter("trainerUsername", trainerUsername)
        .setParameter("trainingTypeId", trainingTypeId)
        .getResultList();

    return result.isEmpty() ? Optional.empty() : Optional.of(result);
  }

  public Optional<List<Training>> getTrainerTrainings(
      String trainerUsername,
      LocalDate fromDate,
      LocalDate toDate,
      String traineeUsername) {
    List<Training> result = entityManager.createQuery("""
        SELECT t FROM Training t
        INNER JOIN t.trainer tr
        INNER JOIN tr.user trainerUser
        INNER JOIN t.trainee te
        INNER JOIN te.user traineeUser
        WHERE trainerUser.username = :trainerUsername
          AND t.trainingDate >= :fromDate
          AND t.trainingDate <= :toDate
          AND traineeUser.username = :traineeUsername
        ORDER BY t.trainingDate DESC
        """, Training.class)
        .setParameter("trainerUsername", trainerUsername)
        .setParameter("fromDate", fromDate)
        .setParameter("toDate", toDate)
        .setParameter("traineeUsername", traineeUsername)
        .getResultList();

    return result.isEmpty() ? Optional.empty() : Optional.of(result);
  }

  public Optional<Training> findById(long id) {
    return Optional.ofNullable(entityManager.find(Training.class, id));
  }

  public void delete(Training training) {
    entityManager.remove(training);
  }

}