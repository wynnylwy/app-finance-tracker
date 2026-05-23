package com.financeflow.api.services;

import com.financeflow.api.models.User;
import com.financeflow.api.repositories.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }
    public User getUserByEmail(String email){
        return userRepository.findUserByEmail(email);
    }

    public User createUser(User user){
        return userRepository.save(user);
    }

}
