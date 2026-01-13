package com.bangvan.userservice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {
    @Id
    private String userId;
    @Indexed(unique = true)
    private String email;
    @Indexed(unique = true)
    private String username;
    private String fullName;
    private String avatarUrl;
    
}
