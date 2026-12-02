package com.mycompany.GymApp.DAO;

import java.util.ArrayList;
import java.util.Optional;
import org.springframework.stereotype.Repository;

import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.TraineeDTO;
import com.mycompany.GymApp.model.users.Trainee;
import com.mycompany.GymApp.model.users.Trainer;
import com.mycompany.GymApp.model.users.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class TraineeDao {

   @PersistenceContext
   private EntityManager entityManager;

   public Optional<Trainee> get(Long id) {
      return Optional.ofNullable(entityManager.find(Trainee.class, id));
   }

   public Optional<Trainee> getByUsername(String username) {
      return entityManager
            .createQuery("SELECT t FROM Trainee t INNER JOIN t.user u WHERE u.username = :username", Trainee.class)
            .setParameter("username", username)
            .getResultStream()
            .findFirst();
   }

   public Trainee save(Trainee trainee) {
      if (trainee.getId() == null) {
         entityManager.persist(trainee);
      }
      return entityManager.merge(trainee);
   }

   public void delete(String username) {
      Trainee trainee = entityManager
            .createQuery("SELECT t FROM Trainee t WHERE t.user.username = :username", Trainee.class)
            .setParameter("username", username)
            .getSingleResult();

      User user = entityManager
            .createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
            .setParameter("username", username)
            .getSingleResult();

      for (Trainer trainer : new ArrayList<>(trainee.getTrainers())) {
         trainer.getTrainees().remove(trainee);
      }
      trainee.getTrainers().clear();

      entityManager.remove(trainee);
      entityManager.remove(user);
   }


   public Long getTotalOfUser() {
      return entityManager
            .createQuery("SELECT COUNT(*) FROM User", Long.class)
            .getSingleResult();
   }

}
