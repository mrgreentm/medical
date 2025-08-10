package com.jjsoft.medical.controllers;

import com.jjsoft.medical.dtos.PatientRequestDTO;
import com.jjsoft.medical.dtos.PatientResponseDTO;
import com.jjsoft.medical.services.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/patients")
@AllArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    public PatientResponseDTO createPatient(
            @RequestBody PatientRequestDTO patientRequestDTO
            ) {
        return patientService.createPatient(patientRequestDTO);
    }
}
