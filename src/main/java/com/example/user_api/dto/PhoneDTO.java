package com.example.user_api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhoneDTO {
    @NotBlank
    private String number;
    @NotBlank private String citycode;
    @NotBlank private String contrycode;

}


