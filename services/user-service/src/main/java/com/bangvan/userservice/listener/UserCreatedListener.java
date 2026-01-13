package com.bangvan.userservice.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.bangvan.userservice.event.UserCreatedEvent;
import com.bangvan.userservice.model.User;
import com.bangvan.userservice.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserCreatedListener {

    private final UserRepository userRepository;

    @RabbitListener(queues = "user.created.queue")
    public void handleUserCreatedEvent(UserCreatedEvent event) {
        try {
            
            if (userRepository.existsById(event.getUserId())) {
                log.warn("User already exists for userId: {}", event.getUserId());
                return;
            }
            
            User user = User.builder()
            .userId(event.getUserId())
            .username(event.getUsername())
            .email(event.getEmail())
            .fullName(event.getFullName())
            .build();

            userRepository.save(user);
        } catch (Exception e) {
         log.error("Error processing UserCreatedEvent", e);

            throw new RuntimeException("Failed to process UserCreatedEvent", e);
        }
    }
    
}
