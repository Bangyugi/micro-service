package com.bangvan.authservice.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bangvan.authservice.dto.AuthResponse;
import com.bangvan.authservice.dto.LoginRequest;
import com.bangvan.authservice.dto.RegisterRequest;
import com.bangvan.authservice.event.UserCreatedEvent;
import com.bangvan.authservice.exception.AuthException;
import com.bangvan.authservice.model.Credential;
import com.bangvan.authservice.repository.CredentialRepository;
import com.bangvan.authservice.security.JwtProvider;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final CredentialRepository credentialRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtUtil;
    private final RabbitTemplate rabbitTemplate;



    public AuthResponse register(RegisterRequest request) {

        if (credentialRepository.existsByUsername(request.getUsername())) {
            throw new AuthException("Username already exists");
        }

        if (credentialRepository.existsByEmail(request.getEmail())) {
            throw new AuthException("Email already exists");
        }

        Credential credential = Credential.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("USER")
                .enable(true)
                .email(request.getEmail())
                .build();

        Credential savedCredential = credentialRepository.save(credential);

      

        UserCreatedEvent userCreatedEvent = UserCreatedEvent.builder()
        .userId(savedCredential.getUserId())
        .username(savedCredential.getUsername())
        .email(savedCredential.getEmail())
        .fullName(request.getFullName())
                .build();

        rabbitTemplate.convertAndSend("user.exchange", "user.created", userCreatedEvent);


        String accessToken = jwtUtil.generateAccessToken(savedCredential.getUserId(), savedCredential.getUsername(), savedCredential.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(credential.getUserId(), credential.getUsername());

        return AuthResponse.builder()
                .userId(savedCredential.getUserId())
                .username(savedCredential.getUsername())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtUtil.getExpirationTime())
                .build();

    }
    
    
    public AuthResponse login(LoginRequest request) {
        Credential credential = credentialRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new AuthException("Invalid username or password"));
        if (!passwordEncoder.matches(request.getPassword(), credential.getPassword()))
        {
            throw new AuthException("Invalid username or password");
        }

        String accessToken = jwtUtil.generateAccessToken(credential.getUserId(), credential.getUsername(), credential.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(credential.getUserId(), credential.getUsername());
        
        return AuthResponse.builder()
                .userId(credential.getUserId())
                .username(credential.getUsername())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtUtil.getExpirationTime())
                .build();

    }
}
