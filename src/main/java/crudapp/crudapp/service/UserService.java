package crudapp.crudapp.service;


import crudapp.crudapp.model.User;

import java.util.List;

public interface UserService {
    List<User> getAll();
    void save(User user);
    void update(User user);
    void delete(Long id);
    User getById(Long id);
}
