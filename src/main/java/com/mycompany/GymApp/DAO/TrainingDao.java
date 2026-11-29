package com.mycompany.GymApp.DAO;

import java.util.HashMap;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.stereotype.Component;

import com.mycompany.GymApp.model.Training;

@Component
public class TrainingDao implements IDao<Training> {

   @Autowired 
   private LocalContainerEntityManagerFactoryBean entityManager;

   @Override
   public Training get(Long id){
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'get'");
   }

   @Override
   public Training save(Long id, Training object){
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'save'");
   }

   @Override
   public void delete(Long id){
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'delete'");
   }

   @Override
   public Training update(Long id, Training object){
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'update'");
   }

   @Override
   public Optional<Training> getByUsername(String username) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'getByUsername'");
   }

}