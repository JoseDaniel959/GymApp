package com.mycompany.GymApp.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.mycompany.GymApp.model.TrainingType;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Component
public class TrainingTypeDAO {

  @PersistenceContext
  private EntityManager entityManager;

  public Optional<TrainingType> findById(Long id) {
    return Optional.ofNullable(entityManager.find(TrainingType.class, id));
  }

  public Optional<List<TrainingType>> getAll() {
    return Optional.ofNullable(entityManager
        .createQuery("SELECT t FROM TrainingType t", TrainingType.class)
        .getResultList());
  }
}
