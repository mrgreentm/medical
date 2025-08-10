package com.jjsoft.medical.dtos;


import lombok.Builder;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
@Builder
public class PatientResponseDTO {
    private UUID userId;
    private String name;
    private Date birthday;
    private String observations;
}
