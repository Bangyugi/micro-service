package com.bangvan.userservice.event;
import java.io.Serializable;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequestEvent  {
     
    private String username;
}
