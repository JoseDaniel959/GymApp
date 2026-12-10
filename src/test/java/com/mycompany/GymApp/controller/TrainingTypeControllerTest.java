package com.mycompany.GymApp.controller;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.mycompany.GymApp.DTO.TrainingTypeDTO;
import com.mycompany.GymApp.service.TrainingTypeService;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(TrainingTypeController.class)
public class TrainingTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TrainingTypeService trainingTypeService;

    @Test
    void listTrainingTypes() throws Exception {
        TrainingTypeDTO trainigType1 = new TrainingTypeDTO(1L, "yoga");
        TrainingTypeDTO trainigType2 = new TrainingTypeDTO(2L, "cardio");
        TrainingTypeDTO trainigType3 = new TrainingTypeDTO(3L, "pesas");
        TrainingTypeDTO trainigType4 = new TrainingTypeDTO(4L, "aeróbico");

        List<TrainingTypeDTO> trainingTypeList = List.of(
                trainigType1,
                trainigType2,
                trainigType3,
                trainigType4);

        Mockito.when(trainingTypeService.getTrainingTypes()).thenReturn(trainingTypeList);

        mockMvc.perform(
                MockMvcRequestBuilders.get("/training-types")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.content()
                        .json("""
                            [
                                {"id":1,"trainingTypeName":"yoga"},
                                {"id":2,"trainingTypeName":"cardio"},
                                {"id":3,"trainingTypeName":"pesas"},
                                {"id":4,"trainingTypeName":"aeróbico"}
                            ]
                                """));
    }

}
