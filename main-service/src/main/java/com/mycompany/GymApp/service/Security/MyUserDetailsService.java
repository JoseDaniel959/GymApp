package com.mycompany.GymApp.service.Security;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mycompany.GymApp.DAO.UserDao;
import com.mycompany.GymApp.model.users.User;
import com.mycompany.GymApp.model.users.UserPrincipal;

@Service
public class MyUserDetailsService implements UserDetailsService {

    private final UserDao userDao;

    public MyUserDetailsService(
            UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Authenticating: " + username);

        Optional<User> user = userDao.getByUsername(username);

        if (user.isEmpty())
            throw new UsernameNotFoundException("Usuario no encontrado");
        return new UserPrincipal(user.get());
    }

}
