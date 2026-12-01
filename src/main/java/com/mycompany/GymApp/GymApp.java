package com.mycompany.GymApp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.mycompany.GymApp.Config.AppConfig;
import com.mycompany.GymApp.DTO.IUserDTO;
import com.mycompany.GymApp.DTO.TraineeDTO;
import com.mycompany.GymApp.DTO.TrainerDTO;
import com.mycompany.GymApp.DTO.TrainingDTO;
import com.mycompany.GymApp.DTO.UserDTO;
import com.mycompany.GymApp.DTO.Requests.Trainee.UpdateTrainerListRequestDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TraineeTrainingsCriteriaRequestDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TrainerTrainingCriteriaRequestDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TrainingRequestDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangeActiveStatusDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangePasswordRequestDTO;
import com.mycompany.GymApp.model.Training;
import com.mycompany.GymApp.model.TrainingType;
import com.mycompany.GymApp.model.users.Trainer;
import com.mycompany.GymApp.model.users.User;
import com.mycompany.GymApp.service.TraineeService;
import com.mycompany.GymApp.service.TrainerService;
import com.mycompany.GymApp.service.TrainingService;
import com.mycompany.GymApp.service.UserService;

public class GymApp {
        private static final Logger logger = Logger.getLogger(GymApp.class.getName());

        public static void main(String[] args) throws Exception {

        }

}
