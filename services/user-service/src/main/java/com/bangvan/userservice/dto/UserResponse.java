package com.bangvan.userservice.dto;


import lombok.*;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private String userId;
    private String email;
    private String username;
    private String fullName;
    private String avatarUrl;
    
}
