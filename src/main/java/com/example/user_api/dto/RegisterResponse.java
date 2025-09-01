package com.example.user_api.dto;

import java.time.Instant;
import java.util.List;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {
    private String id;
    private String name;
    private String email;
    private Instant created;
    private Instant modified;
    private Instant lastLogin;
    private String token;
    private boolean isActive;
    private List<PhoneDTO> phones;
}

