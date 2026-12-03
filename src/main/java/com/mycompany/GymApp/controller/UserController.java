package com.mycompany.GymApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.GymApp.DTO.UserDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangeActiveStatusDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangePasswordRequestDTO;
import com.mycompany.GymApp.DTO.Requests.User.LogInRequestDTO;
import com.mycompany.GymApp.service.UserService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController 
@RequestMapping(value = "/users")
public class UserController {
    
    @Autowired 
    UserService userService;

    @GetMapping("/login")
    public ResponseEntity<UserDTO> logIn(@Valid @RequestBody  LogInRequestDTO logInRequestDTO) throws Exception {
        return ResponseEntity.ok(userService.logIn(logInRequestDTO));
    }

    @PutMapping("/change-password")
    public ResponseEntity<UserDTO> changePassword(@Valid @RequestBody ChangePasswordRequestDTO changePasswordRequestDTO) throws Exception{
        return ResponseEntity.ok(userService.changePassWord(changePasswordRequestDTO));
    }
    
    @PatchMapping("/change-active-status")
    public ResponseEntity<UserDTO> changeActiveStatus(@RequestBody @Valid ChangeActiveStatusDTO changeActiveStatusDTO ) throws Exception{
        return ResponseEntity.ok(userService.changeActiveStatusUser(changeActiveStatusDTO));

    }
}
