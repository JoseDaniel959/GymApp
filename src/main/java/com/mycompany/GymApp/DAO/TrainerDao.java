package com.mycompany.GymApp.DAO;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.mycompany.GymApp.model.users.Trainer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class TrainerDao {

   @PersistenceContext
   private EntityManager entityManager;

   public Optional<Trainer> get(Long id) {
      return Optional.ofNullable(entityManager.find(Trainer.class, id));
   }

   public Optional<Trainer> getByUsername(String username) {
      return entityManager
            .createQuery("SELECT t FROM Trainer t INNER JOIN t.user u WHERE u.username = :username", Trainer.class)
            .setParameter("username", username)
            .getResultStream()
            .findFirst();
   }

   public Trainer save(Trainer trainer) {
      entityManager.persist(trainer);
      return this.getByUsername(trainer.getUser().getUsername()).get();
   }

   public Optional<List<Trainer>> getTrainersNotAssignedToTrainee(String traineeUsername) {
      List<Trainer> result = entityManager.createQuery("""
            SELECT tr FROM Trainer tr
            WHERE tr.id NOT IN (
                SELECT t.id FROM Trainee te
                JOIN te.trainers t
                JOIN te.user u
                WHERE u.username = :traineeUsername
            )
            """, Trainer.class)
            .setParameter("traineeUsername", traineeUsername)
            .getResultList();

      return result.isEmpty() ? Optional.empty() : Optional.of(result);
   }

   public Long getTotalOfUser() {
      return entityManager
            .createQuery("SELECT COUNT(*) FROM User", Long.class)
            .getSingleResult();
   }

   public List<Trainer> getTrainersByIds(Collection<Long> ids) {
      return entityManager.createQuery(
            "SELECT tr FROM Trainer tr WHERE tr.id IN :ids", Trainer.class)
            .setParameter("ids", ids)
            .getResultList();
   }

}