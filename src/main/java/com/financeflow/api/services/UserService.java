package com.financeflow.api.services;

import com.financeflow.api.controllers.dto.UserRequestDto;
import com.financeflow.api.controllers.dto.UserResponseDto;
import com.financeflow.api.exceptions.ResourceNotFoundException;
import com.financeflow.api.models.User;
import com.financeflow.api.repositories.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public UserResponseDto getUserById(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return UserResponseDto.from(user);
    }

    public UserResponseDto getUserByEmail(String email) {
        User user = userRepository.findUserByEmail(email);
        if (user == null) throw new ResourceNotFoundException("User not found");
        return UserResponseDto.from(user);
    }

    public UserResponseDto createUser(UserRequestDto dto) {
        User user = new User();
        user.setEmail(dto.getEmail());
        user.setPasswordHash(dto.getPasswordHash());
        return UserResponseDto.from(userRepository.save(user));
    }

    public UserResponseDto updateUser(UUID userId, UserRequestDto dto) {
        User currentUser = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("Unable to update, user not found"));
        currentUser.setEmail(dto.getEmail());
        currentUser.setPasswordHash(dto.getPasswordHash());
        return UserResponseDto.from(userRepository.save(currentUser));
    }

    public void deleteUser(UUID userId) {
        if (!userRepository.existsById(userId))
            throw new ResourceNotFoundException("Unable to delete, user not found");
        userRepository.deleteById(userId);
    }
}