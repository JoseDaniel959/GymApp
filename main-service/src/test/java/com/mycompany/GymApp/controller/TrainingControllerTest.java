package com.mycompany.GymApp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.mycompany.GymApp.DTO.Requests.Training.TraineeTrainingsCriteriaRequestDTO;
import com.mycompany.GymApp.DTO.Requests.Training.TrainerTrainingCriteriaRequestDTO;
import com.mycompany.GymApp.DTO.TrainingDTO;
import com.mycompany.GymApp.service.TrainingService;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(TrainingController.class)
public class TrainingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TrainingService trainingService;

    private static final String TRAINING_JSON = """
            {"id":1,"traineeId":10,"trainerId":20,"trainingName":"Morning yoga",
             "trainingType":1,"trainingDate":"2025-03-10","trainingDuration":60}
            """;

    private TrainingDTO training() {
        return new TrainingDTO(1L, 10L, 20L, "Morning yoga", 1L,
                LocalDate.of(2025, 3, 10), 60L);
    }

    @Test
    void addTraining_validRequest_returnsTraining() throws Exception {
        TrainingDTO request = new TrainingDTO(null, 10L, 20L, "Morning yoga", 1L,
                LocalDate.of(2025, 3, 10), 60L);

        Mockito.when(trainingService.addTraining(eq(request))).thenReturn(training());

        mockMvc.perform(post("/trainings")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"traineeId":10,"trainerId":20,"trainingName":"Morning yoga",
                         "trainingType":1,"trainingDate":"2025-03-10","trainingDuration":60}
                        """))
                .andExpect(status().isOk())
                .andExpect(content().json(TRAINING_JSON, true));

        Mockito.verify(trainingService).addTraining(eq(request));
    }

    @Test
    void addTraining_missingFields_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/trainings")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"traineeId":10,"trainerId":20}
                        """))
                .andExpect(status().isBadRequest());

        Mockito.verifyNoInteractions(trainingService);
    }

    @Test
    void getTraineeTrainings_returnsTrainingList() throws Exception {
        Mockito.when(trainingService.getTraineeTrainingByCriteria(any(TraineeTrainingsCriteriaRequestDTO.class)))
                .thenReturn(List.of(training()));

        mockMvc.perform(get("/trainings/trainee")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().json("[" + TRAINING_JSON + "]", true));

        Mockito.verify(trainingService).getTraineeTrainingByCriteria(any(TraineeTrainingsCriteriaRequestDTO.class));
    }

    @Test
    void getTrainerTrainings_returnsTrainingList() throws Exception {
        Mockito.when(trainingService.getTrainerTrainingByCriteria(any(TrainerTrainingCriteriaRequestDTO.class)))
                .thenReturn(List.of(training()));

        mockMvc.perform(get("/trainings/trainer")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(content().json("[" + TRAINING_JSON + "]", true));

        Mockito.verify(trainingService).getTrainerTrainingByCriteria(any(TrainerTrainingCriteriaRequestDTO.class));
    }
}