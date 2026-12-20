package com.mycompany.GymApp.controller;

import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.mycompany.GymApp.DTO.TrainerDTO;
import com.mycompany.GymApp.service.TrainerService;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(TrainerController.class)
public class TrainerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TrainerService trainerService;

    private static final String TRAINER_JSON = """
            {"id":1,"firstName":"Jane","lastName":"Smith","username":"jane.smith",
             "isActive":true,"specialization":2}
            """;

    private TrainerDTO trainer() {
        return new TrainerDTO(1L, "Jane", "Smith", "jane.smith", true, 2L);
    }

    @Test
    void getTrainerByUsername_returnsTrainer() throws Exception {
        Mockito.when(trainerService.selectByUsername("jane.smith")).thenReturn(trainer());

        mockMvc.perform(get("/trainers/jane.smith").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(TRAINER_JSON, true));

        Mockito.verify(trainerService).selectByUsername("jane.smith");
    }

    @Test
    void trainerRegistration_validRequest_returnsTrainer() throws Exception {
        TrainerDTO request = new TrainerDTO(null, "Jane", "Smith", "jane.smith", true, 2L);

        Mockito.when(trainerService.create(eq(request))).thenReturn(trainer());

        mockMvc.perform(post("/trainers/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"firstName":"Jane","lastName":"Smith","username":"jane.smith",
                             "isActive":true,"specialization":2}
                            """))
                .andExpect(status().isOk())
                .andExpect(content().json(TRAINER_JSON, true));

        Mockito.verify(trainerService).create(eq(request));
    }

    @Test
    void updateTrainer_validRequest_returnsUpdatedTrainer() throws Exception {
        Mockito.when(trainerService.update(eq(1L), eq(trainer()))).thenReturn(trainer());

        mockMvc.perform(put("/trainers/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(TRAINER_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(TRAINER_JSON, true));

        Mockito.verify(trainerService).update(eq(1L), eq(trainer()));
    }

    @Test
    void trainerRegistration_invalidRequest_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/trainers/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"firstName":"","lastName":"Smith","username":"jane.smith",
                             "isActive":true,"specialization":-1}
                            """))
                .andExpect(status().isBadRequest());

        Mockito.verifyNoInteractions(trainerService);
    }
}