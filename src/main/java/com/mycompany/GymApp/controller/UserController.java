package com.mycompany.GymApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.GymApp.DTO.UserDTO;
import com.mycompany.GymApp.DTO.Requests.User.LogInRequestDTO;
import com.mycompany.GymApp.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequestMapping(value = "/users")
public class UserController {
    
    @Autowired 
    UserService userService;

    @GetMapping("/login")
    public ResponseEntity<UserDTO> logIn(@RequestBody  LogInRequestDTO logInRequestDTO) throws Exception {
        return ResponseEntity.ok(userService.logIn(logInRequestDTO));

    }
    
}
