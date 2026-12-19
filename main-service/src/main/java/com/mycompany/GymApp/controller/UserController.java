package com.mycompany.GymApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mycompany.GymApp.DTO.UserDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangeActiveStatusDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangePasswordRequestDTO;
import com.mycompany.GymApp.DTO.Requests.User.LogInRequestDTO;
import com.mycompany.GymApp.service.UserService;
import jakarta.validation.Valid;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping(value = "/users")
public class UserController {

    final UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public ResponseEntity<UserDTO> logIn(@Valid @RequestBody LogInRequestDTO logInRequestDTO) throws Exception {
        HttpHeaders headers = new HttpHeaders();
        headers.add("access_token",
                userService.generateToken(logInRequestDTO.username())
            );
        UserDTO userDTO = userService.logIn(logInRequestDTO);
        ResponseEntity<UserDTO> responseEntity = new ResponseEntity<>(
                userDTO,
                headers,
                HttpStatusCode.valueOf(200));
        return responseEntity;
    }

    @PutMapping("/change-password")
    public ResponseEntity<UserDTO> changePassword(@Valid @RequestBody ChangePasswordRequestDTO changePasswordRequestDTO)
            throws Exception {
        return ResponseEntity.ok(userService.changePassWord(changePasswordRequestDTO));
    }

    @PatchMapping("/change-active-status")
    public ResponseEntity<UserDTO> changeActiveStatus(@RequestBody @Valid ChangeActiveStatusDTO changeActiveStatusDTO)
            throws Exception {
        return ResponseEntity.ok(userService.changeActiveStatusUser(changeActiveStatusDTO));

    }
}
