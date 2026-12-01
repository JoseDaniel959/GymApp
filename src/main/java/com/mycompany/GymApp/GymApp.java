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
                logger.log(Level.INFO, "Application started");
                ApplicationContext gymApp = new AnnotationConfigApplicationContext(AppConfig.class);
                Facade facade = (Facade) gymApp.getBean("facade");

                TraineeService traineeService = ((TraineeService) facade.getTraineeService());

                TrainerService trainerService = ((TrainerService) facade.getTrainerService());

                TrainingService trainingService = ((TrainingService) facade.getTrainingService());

                UserService userService = ((UserService) facade.getUserService());

                // 1. Create Trainee profile
                TrainerDTO newTrainerDTO = new TrainerDTO(
                                null,
                                "Michael",
                                "Torres",
                                "Michael.Torres",
                                true,
                                new TrainingType("STRENGTH"));

                TrainerDTO newTrainer = trainerService.create(newTrainerDTO);

                // 2 . Create Trainer Profile
                TraineeDTO newTraineeDTO = new TraineeDTO(
                                null,
                                "John",
                                "Doe",
                                "john.doe",
                                true,
                                LocalDate.of(1995, 5, 20),
                                "123 Main Street, Medellín");
                TraineeDTO newTrainee = traineeService.create(newTraineeDTO);

                // 3. Trainee username and password matching.
                TraineeDTO selectedTrainee = traineeService.logIn("Olivia.Davis", "pass1234");
                System.out.println("logged trainee " + selectedTrainee);

                // 4. Trainee username and password matching.
                TrainerDTO selectedTrainer = trainerService.logIn("John.Smith", "pass1234");
                System.out.println("logged trainer " + selectedTrainer);

                // 5. Select Trainer profile by username.
                TrainerDTO trainerDTO = trainerService.selectByUsername("John.Smith");
                System.out.println("selected trainer " + trainerDTO);

                // 6. Select Trainee profile by username
                TraineeDTO trainee = traineeService.selectByUsername("Liam.Brown");
                System.out.println("selected trainee " + trainee);

                // 7 & 8 Change password of Trainee and Traineer
                UserDTO trainerUser = userService.changePassWord(
                                new ChangePasswordRequestDTO("John.Smith",
                                                "pass1234",
                                                "123"));

                UserDTO tranieeUser = userService.changePassWord(
                                new ChangePasswordRequestDTO("Liam.Brown",
                                                "pass1234",
                                                "1253"));

                // 9 & 10 Update Trainee and Traineer
                TrainerDTO trainerToUpdate = new TrainerDTO(
                                1L,
                                "John",
                                "Arango",
                                "null",
                                true,
                                new TrainingType("Zumba"));

                IUserDTO updatedTrainer = userService.updatedUser(trainerToUpdate);
                System.out.println("Update trainer " + updatedTrainer);

                TraineeDTO traineeToUpdate = new TraineeDTO(
                                5L,
                                "Liam",
                                "Bustamante",
                                "Liam.Brown",
                                true,
                                LocalDate.of(1997, 3, 14),
                                "456 Oak Avenue");
                IUserDTO updatedTrainee = userService.updatedUser(traineeToUpdate);

                System.out.println("Update trainee " + updatedTrainee);

                // 11 & 12 Activate/De-activate trainee or Traineer.

                // Para Trainee
                ChangeActiveStatusDTO changeTraineeStatutsTrainee = new ChangeActiveStatusDTO(5L, false);
                UserDTO traineeWithNewStatus = userService.changeActiveStatusUser(changeTraineeStatutsTrainee);
                System.out.println("new stauts of Trainee " + traineeWithNewStatus);

                // Para Trainer

                ChangeActiveStatusDTO changeTraineeStatutsTraineer = new ChangeActiveStatusDTO(1L, false);
                UserDTO trainerWithNewStatus = userService.changeActiveStatusUser(changeTraineeStatutsTraineer);
                System.out.println("new stauts of Traineer " + trainerWithNewStatus);

                // 13. Delete trainee profile by username.
                traineeService.deleteByUsername("Liam.Brown");

                // 14. Get Trainee Trainings List by trainee username and criteria (from date,
                // to date, trainer name, training type).

                TraineeTrainingsCriteriaRequestDTO traineeCriteria = new TraineeTrainingsCriteriaRequestDTO(
                                "Noah.Wilson", // trainee username (trainee 3)
                                LocalDate.of(2025, 1, 1), // fromDate
                                LocalDate.of(2025, 1, 31), // toDate
                                "Carlos.Ramirez", // trainer username (trainer 3)
                                3L); // trainingType: training_type_name of id 1

                List<Training> trainings = trainingService.getTraineeTrainingByCriteria(traineeCriteria);
                System.out.println("Trainings del trainee " + trainings);

                // 15. Get Trainer Trainings List by trainer username and criteria (from date,
                // to date, trainee name).
                TrainerTrainingCriteriaRequestDTO trainerCriteria = new TrainerTrainingCriteriaRequestDTO(
                                "Carlos.Ramirez", // trainer username (trainer 3)
                                LocalDate.of(2025, 1, 1), // fromDate
                                LocalDate.of(2025, 1, 31), // toDate
                                "Mia.Anderson"); // trainee username (trainee 6)

                List<Training> trainerTrainings = trainingService.getTrainerTrainingByCriteria(trainerCriteria);
                System.out.println("Trainings del trainer " + trainings);

                // 16 Add training
                TrainingRequestDTO trainingRequestDTO = new TrainingRequestDTO(
                                2L,
                                1L,
                                "new training",
                                1L,
                                LocalDate.now(),
                                200L);

                TrainingDTO newtTrainingDTO = trainingService.addTraining(trainingRequestDTO);
                System.out.println("Nuevo training " + newtTrainingDTO);

                // 17. Get trainers list that not assigned on trainee by trainee's username.
                List<Trainer> trainers = trainingService.getTrainersNotAssignedToTrainee("Noah.Wilson");
                System.out.println("not assigned trainers " + trainers.toString());

        }

}
