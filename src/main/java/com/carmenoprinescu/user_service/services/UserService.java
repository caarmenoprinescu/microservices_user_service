package com.carmenoprinescu.user_service.services;

import com.carmenoprinescu.user_service.models.User;
import com.carmenoprinescu.user_service.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UserService {

    private final UserRepository userRepository;

    public User createUser(User user) {

        return userRepository.save(user);

    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

    }

}