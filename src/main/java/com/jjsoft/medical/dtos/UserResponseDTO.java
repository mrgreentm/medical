package com.jjsoft.medical.dtos;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
public class UserResponseDTO {
    private String name;
    private String email;
    private List<PatientResponseDTO> patients;
}
