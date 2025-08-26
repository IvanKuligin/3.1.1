package crudapp.crudapp.service;




import crudapp.crudapp.dao.UserRepository;
import crudapp.crudapp.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository  userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public List<User> getAll () {
        return userRepository.findAll();
    }

    @Override
    @Transactional
    public void save (User user) {
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void update (User user) {
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void delete (Long id) {
        userRepository.deleteById(id);
    }

    @Override
    @Transactional
    public User getById (Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
