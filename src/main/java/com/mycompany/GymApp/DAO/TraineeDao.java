package com.mycompany.GymApp.DAO;

import java.util.Optional;


import org.springframework.stereotype.Repository;

import com.mycompany.GymApp.model.users.Trainee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository 
public class TraineeDao implements IDao<Trainee> {

   @PersistenceContext
   private EntityManager entityManager;

   @Override
   public Trainee get(Long id) {
      return entityManager.find(Trainee.class, id);
   }

   @Override
   public Optional<Trainee> getByUsername(String username) {
      return entityManager
            .createQuery("SELECT t FROM Trainee t INNER JOIN t.user u WHERE u.username = :username", Trainee.class)
            .setParameter("username", username)
            .getResultStream()
            .findFirst();
   }

   @Override
   public Trainee save(Long id, Trainee object) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'save'");
   }

   @Override
   public void delete(Long id) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'delete'");
   }

   @Override
   public Trainee update(Long id, Trainee object) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'update'");
   }

}
