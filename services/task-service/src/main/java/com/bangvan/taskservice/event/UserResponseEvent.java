package com.bangvan.taskservice.event;

import java.io.Serializable;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseEvent {
     
    private Boolean isExists;
    private String userId;
    private String email;
    private String username;
    private String fullName;
    private String avatarUrl;
    
}
