package com.jjsoft.medical.services;

import com.jjsoft.medical.dtos.PatientRequestDTO;
import com.jjsoft.medical.dtos.PatientResponseDTO;

public interface PatientService {
    PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO);
}
