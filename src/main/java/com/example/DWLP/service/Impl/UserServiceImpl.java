package com.example.DWLP.service.Impl;

import com.example.DWLP.model.User;
import com.example.DWLP.repository.UserRepository;
import com.example.DWLP.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        userRepository.save(user);
        return user;
    }

    @Override
    public User getUser(Integer Id) {
        User user = userRepository.getById(Id);
        return user;
    }
}
