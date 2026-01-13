package com.bangvan.authservice.event;

import java.io.Serializable;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCreatedEvent implements Serializable{

     

    private String userId;
    private String username;
    private String email;
    private String fullName;
}
