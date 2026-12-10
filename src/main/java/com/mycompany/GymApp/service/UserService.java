package com.mycompany.GymApp.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import com.mycompany.GymApp.DAO.UserDao;
import com.mycompany.GymApp.DTO.IUserDTO;
import com.mycompany.GymApp.DTO.Mapper;
import com.mycompany.GymApp.DTO.UserDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangeActiveStatusDTO;
import com.mycompany.GymApp.DTO.Requests.User.ChangePasswordRequestDTO;
import com.mycompany.GymApp.DTO.Requests.User.LogInRequestDTO;
import com.mycompany.GymApp.Logger.CrudLogger;
import com.mycompany.GymApp.model.users.User;

import jakarta.transaction.Transactional;

@Service
public class UserService {

    private final UserDao userDao;

    private static final CrudLogger logger = CrudLogger.of(User.class);

    UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    @Transactional
    public UserDTO changePassWord(ChangePasswordRequestDTO dto) throws Exception {
        Optional<User> userOptional = userDao.getByUsername(dto.username());

        if (userOptional.isEmpty()) {
            throw new Exception("User does not exist");
        } else if (!userOptional.get().getPassword().equals(dto.oldPasssord())) {
            throw new Exception("Incorrect old password");
        }

        User user = userOptional.get();
        user.setPassword(dto.newPassword());

        User userWithPassWordChanged = userDao.update(user);

        logger.updated(userWithPassWordChanged.getId());
        return Mapper.toUserDTO(userWithPassWordChanged);
    }

    @Transactional
    public IUserDTO updatedUser(IUserDTO Iuser) throws Exception {
        Optional<User> userOptional = userDao.getById(Iuser.id());

        if (userOptional.isEmpty()) {
            throw new Exception("User does not exist");
        }
        User userToUpdate = userOptional.get();

        userToUpdate.setFirstName(Iuser.firstName());
        userToUpdate.setLastName(Iuser.lastName());
        userToUpdate.setUsername(Iuser.username());
        userToUpdate.setIsActive(Iuser.isActive());

        userDao.update(userToUpdate);

        logger.updated(userToUpdate.getId());
        return Iuser;

    }

    @Transactional
    public UserDTO changeActiveStatusUser(ChangeActiveStatusDTO changeActiveStatusDTO) throws Exception {
        Optional<User> userOptional = userDao.getById(changeActiveStatusDTO.userId());

        if (userOptional.isEmpty()) {
            throw new Exception("User does not exist");
        }

        User userToUpdate = userOptional.get();
        userToUpdate.setIsActive(changeActiveStatusDTO.newActiveStatus());

        logger.updated(userToUpdate.getId());

        return Mapper.toUserDTO(userToUpdate);

    }

    @Transactional
    public UserDTO logIn(LogInRequestDTO logInRequestDTO) throws Exception {
        Optional<User> userOptional = userDao.getByUsername(logInRequestDTO.username());

        if (userOptional.isEmpty()) {
            throw new Exception("Usuario o Contraseña Incorrecto");
        } else if (!userOptional.get().getPassword().equals(logInRequestDTO.password())) {
            throw new Exception("Usuario o Contraseña Incorrecto");
        }

        return Mapper.toUserDTO(userOptional.get());

    }
}
