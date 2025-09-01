package com.example.user_api.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    @NotBlank
    private String name;

    @NotBlank
    @Email // We'll also validate with regex configurable later
    private String email;

    @NotBlank
    private String password;

    @NotNull
    @Size(min = 1)
    private List<PhoneDTO> phones;
    // getters/setters
}
