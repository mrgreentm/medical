package com.jjsoft.medical.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class UserRequestDTO {
    @NotNull
    private String name;

    @Email
    @NotNull
    private String email;

    @Min(6)
    @NotNull
    private String password;
}
