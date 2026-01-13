package com.bangvan.userservice.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.bangvan.userservice.event.UserRequestEvent;
import com.bangvan.userservice.event.UserResponseEvent;
import com.bangvan.userservice.repository.UserRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserListener {

    private final UserRepository userRepository;

    @RabbitListener(queues = "user.queue")
    public UserResponseEvent handleGetUserListener(UserRequestEvent request) {
        

        
        return userRepository.findByUsername(request.getUsername())
        .map(user -> UserResponseEvent.builder()
            .isExists(true)
            .userId(user.getUserId())
            .email(user.getEmail())
            .username(user.getUsername())
            .fullName(user.getFullName())
            .avatarUrl(user.getAvatarUrl())
            .build()
                ).orElse(UserResponseEvent.builder().isExists(false).username(request.getUsername()).build());
    }
        
    
    
}
