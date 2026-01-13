package com.bangvan.userservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bangvan.userservice.dto.UpdateUserRequest;
import com.bangvan.userservice.dto.UserResponse;
import com.bangvan.userservice.exception.UserNotFoundException;
import com.bangvan.userservice.model.User;
import com.bangvan.userservice.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository userRepository;

    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .userId(user.getUserId())
                .email(user.getEmail())
                .avatarUrl(user.getAvatarUrl())
                .username(user.getUsername())
                .fullName(user.getFullName())
                .build();
    }

    public UserResponse getUserById(String userId) {
        User user = userRepository.findByUserId(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

        return mapToResponse(user);
    }

    public List<UserResponse> getAllUser() {
        return userRepository.findAll().stream().map(user -> mapToResponse(user)).toList();
    }

    public UserResponse updateUser(UpdateUserRequest request, String userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }

        if (request.getFullName() != null) {
            user.setFullName(request.getFullName());
        }

        if (request.getAvatarUrl() != null) {
            user.setAvatarUrl(request.getAvatarUrl());
        }

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

  
}
