package com.jjsoft.medical.dtos;

import jakarta.validation.constraints.Email;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UserResponseDTO {
    private String name;
    private String email;
}
