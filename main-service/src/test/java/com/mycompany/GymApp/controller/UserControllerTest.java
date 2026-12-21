package com.mycompany.GymApp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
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

import com.mycompany.GymApp.DTO.UserDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangeActiveStatusDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangePasswordRequestDTO;
import com.mycompany.GymApp.DTO.Requests.User.LogInRequestDTO;
import com.mycompany.GymApp.service.UserService;

@AutoConfigureMockMvc(addFilters = false)
@WebMvcTest(UserController.class)
public class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    private static final String ACTIVE_USER_JSON = """
            {"id":1,"firstName":"John","lastName":"Doe","username":"john.doe","isActive":true}
            """;

    // ---------- /users/login ----------

    @Test
    void logIn_validRequest_returnsUser() throws Exception {
        UserDTO userDTO = new UserDTO(1L, "John", "Doe", "john.doe", true);

        Mockito.when(userService.logIn(any(LogInRequestDTO.class))).thenReturn(userDTO);

        mockMvc.perform(get("/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"john.doe","password":"secret123"}
                        """))
                .andExpect(status().isOk())
                .andExpect(content().json(ACTIVE_USER_JSON, true));

        Mockito.verify(userService).logIn(any(LogInRequestDTO.class));
    }

    @Test
    void logIn_invalidRequest_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/users/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"","password":""}
                        """))
                .andExpect(status().isBadRequest());

        Mockito.verifyNoInteractions(userService);
    }

    @Test
    void logIn_missingBody_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/users/login")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());

        Mockito.verifyNoInteractions(userService);
    }

    // ---------- /users/change-password ----------

    @Test
    void changePassword_validRequest_returnsUser() throws Exception {
        ChangePasswordRequestDTO request = new ChangePasswordRequestDTO("john.doe", "secret123", "newSecret456");
        UserDTO userDTO = new UserDTO(1L, "John", "Doe", "john.doe", true);

        Mockito.when(userService.changePassWord(eq(request))).thenReturn(userDTO);

        mockMvc.perform(put("/users/change-password")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"john.doe","oldPasssord":"secret123","newPassword":"newSecret456"}
                        """))
                .andExpect(status().isOk())
                .andExpect(content().json(ACTIVE_USER_JSON, true));

        Mockito.verify(userService).changePassWord(eq(request));
    }

    @Test
    void changePassword_invalidRequest_returnsBadRequest() throws Exception {
        mockMvc.perform(put("/users/change-password")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"","oldPassword":"","newPassword":""}
                        """))
                .andExpect(status().isBadRequest());

        Mockito.verifyNoInteractions(userService);
    }

    // ---------- /users/change-active-status ----------

    @Test
    void changeActiveStatus_validRequest_returnsUser() throws Exception {
        ChangeActiveStatusDTO request = new ChangeActiveStatusDTO(1L, false);
        UserDTO userDTO = new UserDTO(1L, "John", "Doe", "john.doe", false);

        Mockito.when(userService.changeActiveStatusUser(eq(request))).thenReturn(userDTO);

        mockMvc.perform(patch("/users/change-active-status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"userId":1,"newActiveStatus":false}
                        """))
                .andExpect(status().isOk())
                .andExpect(content().json("""
                        {"id":1,"firstName":"John","lastName":"Doe","username":"john.doe","isActive":false}
                        """, true));

        Mockito.verify(userService).changeActiveStatusUser(eq(request));
    }

    @Test
    void changeActiveStatus_invalidRequest_returnsBadRequest() throws Exception {
        mockMvc.perform(patch("/users/change-active-status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isBadRequest());

        Mockito.verifyNoInteractions(userService);
    }
}