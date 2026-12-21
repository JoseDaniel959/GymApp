package com.mycompany.GymApp.service;
 
import java.util.Optional;
 
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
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
import com.mycompany.GymApp.service.Security.JWTService;
import com.mycompany.GymApp.service.Security.LoginAttemptService;
import jakarta.transaction.Transactional;
 
@Service
public class UserService {
 
    private static final CrudLogger logger = CrudLogger.of(User.class);
 
    private final UserDao userDao;
    private final JWTService jwtService;
    private final AuthenticationManager authManager;
    private final LoginAttemptService loginAttemptService;
    private final PasswordEncoder passwordEncoder;
 
    UserService(
            UserDao userDao,
            JWTService jwtService,
            AuthenticationManager authManager,
            LoginAttemptService loginAttemptService,
            PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.jwtService = jwtService;
        this.authManager = authManager;
        this.loginAttemptService = loginAttemptService;
        this.passwordEncoder = passwordEncoder;
    }
 
    @Transactional
    public UserDTO logIn(LogInRequestDTO logInRequestDTO) {
        authenticateWithProtection(logInRequestDTO.username(), logInRequestDTO.password());
 
        User user = userDao.getByUsername(logInRequestDTO.username())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));
 
        return Mapper.toUserDTO(user);
    }
 
    public String generateToken(String username) {
        return jwtService.generateToken(username);
    }
 
    @Transactional
    public UserDTO changePassWord(ChangePasswordRequestDTO dto) {
        authenticateWithProtection(dto.username(), dto.oldPassword());
 
        User user = userDao.getByUsername(dto.username())
                .orElseThrow(() -> new BadCredentialsException("Invalid credentials"));
 
        user.setPassword(passwordEncoder.encode(dto.newPassword()));
 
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
 
    public boolean isUserAuthenticated(String username, String password) {
        authenticateWithProtection(username, password);
        return true;
    }
 
    private void authenticateWithProtection(String username, String password) {
        if (loginAttemptService.isBlocked(username)) {
            long seconds = loginAttemptService.remainingBlockSeconds(username);
            throw new LockedException("Too many failed attempts. Try again in " + seconds + " seconds.");
        }
 
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        } catch (BadCredentialsException e) {
            loginAttemptService.recordFailure(username); // 3rd failure starts the 5-minute block
            throw e;
        }
 
        loginAttemptService.recordSuccess(username);
    }
}
 