package com.mycompany.GymApp.DAO;

import java.util.HashMap;
import java.util.Optional;
import java.util.Map.Entry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.stereotype.Component;
import com.mycompany.GymApp.model.users.Trainer;

@Component
public class TrainerDao implements IDao<Trainer> {

   @Autowired 
   private LocalContainerEntityManagerFactoryBean entityManager;

   @Override
   public Trainer get(Long id){
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'get'");
   }

   @Override
   public Trainer save(Long id, Trainer object){
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'save'");
   }

   @Override
   public void delete(Long id){
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'delete'");
   }

   @Override
   public Trainer update(Long id, Trainer object){
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'update'");
   }

   @Override
   public Optional<Trainer> getByUsername(String username) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'getByUsername'");
   }

   // public boolean isUsernameSelected(String usernameToSearch) {
   // boolean isPresent = false;

   // for (Entry<Long, Trainer> trainer : trainerMemory.entrySet()) {
   // if (trainer.getValue().getUsername().equals(usernameToSearch)) {
   // isPresent = true;
   // }
   // }
   // return isPresent;
   // }


}