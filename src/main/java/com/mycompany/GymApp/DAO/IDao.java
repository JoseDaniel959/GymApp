package com.mycompany.GymApp.DAO;

import java.util.Optional;

public interface IDao<T> {
    T get(Long id);
    T save(Long id, T object);
    void delete(Long id);
    T update(Long id, T object);
    Optional<T> getByUsername(String username);

}
