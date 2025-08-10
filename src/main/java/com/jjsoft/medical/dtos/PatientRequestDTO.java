package com.jjsoft.medical.dtos;

import lombok.Builder;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Builder
@Data
public class PatientRequestDTO {
    private String name;
    private UUID user_id;
    private Date birthday;
    private String observations;
}
