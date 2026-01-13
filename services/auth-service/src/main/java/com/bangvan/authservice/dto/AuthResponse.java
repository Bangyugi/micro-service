package com.bangvan.authservice.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String userId;
    private String username;
    private String accessToken;
    private String refreshToken;
    private Long expiresIn;
}
