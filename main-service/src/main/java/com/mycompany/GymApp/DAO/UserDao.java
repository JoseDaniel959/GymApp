package com.mycompany.GymApp.DAO;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.mycompany.GymApp.model.users.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    public Optional<User> getById(Long userId) {
        return Optional.ofNullable(entityManager.find(User.class, userId));

    }

    public Optional<User> getByUsername(String username) {
        System.out.println("username from dao" + username);
        return entityManager
                .createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                .setParameter("username", username)
                .getResultList()
                .stream()
                .findFirst();
    }

    public User update(User user) {
        entityManager.merge(user);
        return this.getByUsername(user.getUsername()).get();
    }
}
