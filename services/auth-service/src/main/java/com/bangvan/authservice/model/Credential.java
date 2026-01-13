package com.bangvan.authservice.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "credentials")
public class Credential {

    @Id
    private String userId;
    @Indexed(unique = true)
    private String username;
    private String password;
    private String role;
    private String email;
    private Boolean enable;
    
}
