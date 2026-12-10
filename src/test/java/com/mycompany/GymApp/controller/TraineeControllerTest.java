package com.mycompany.GymApp.controller;

import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.mycompany.GymApp.DTO.TraineeDTO;
import com.mycompany.GymApp.service.TraineeService;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(TraineeController.class)
public class TraineeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TraineeService traineeService;

    private static final String TRAINEE_JSON = """
            {"id":1,"firstName":"John","lastName":"Doe","username":"john.doe",
             "isActive":true,"dateOfBirth":"2000-01-15","address":"Calle 10 #20-30"}
            """;

    private TraineeDTO trainee() {
        return new TraineeDTO(1L, "John", "Doe", "john.doe", true,
                LocalDate.of(2000, 1, 15), "Calle 10 #20-30");
    }

    @Test
    void getTraineeByUsername_returnsTrainee() throws Exception {
        Mockito.when(traineeService.selectByUsername("john.doe")).thenReturn(trainee());

        mockMvc.perform(get("/trainees/john.doe").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(TRAINEE_JSON, true));

        Mockito.verify(traineeService).selectByUsername("john.doe");
    }

    @Test
    void traineeRegistration_validRequest_returnsTrainee() throws Exception {
        TraineeDTO request = new TraineeDTO(null, "John", "Doe", null, true,
                LocalDate.of(2000, 1, 15), "Calle 10 #20-30");

        Mockito.when(traineeService.create(eq(request))).thenReturn(trainee());

        mockMvc.perform(post("/trainees/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {"firstName":"John","lastName":"Doe","isActive":true,
                             "dateOfBirth":"2000-01-15","address":"Calle 10 #20-30"}
                            """))
                .andExpect(status().isOk())
                .andExpect(content().json(TRAINEE_JSON, true));

        Mockito.verify(traineeService).create(eq(request));
    }

    @Test
    void updateTrainee_validRequest_returnsUpdatedTrainee() throws Exception {
        Mockito.when(traineeService.update(eq(1L), eq(trainee()))).thenReturn(trainee());

        mockMvc.perform(put("/trainees/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(TRAINEE_JSON))
                .andExpect(status().isOk())
                .andExpect(content().json(TRAINEE_JSON, true));

        Mockito.verify(traineeService).update(eq(1L), eq(trainee()));
    }

    @Test
    void deleteTrainee_returnsOk() throws Exception {
        mockMvc.perform(delete("/trainees/john.doe"))
                .andExpect(status().isOk());

        Mockito.verify(traineeService).deleteByUsername("john.doe");
    }
}