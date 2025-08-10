package com.jjsoft.medical.services.impl;

import com.jjsoft.medical.dtos.PatientRequestDTO;
import com.jjsoft.medical.dtos.PatientResponseDTO;
import com.jjsoft.medical.dtos.UserRequestDTO;
import com.jjsoft.medical.dtos.UserResponseDTO;
import com.jjsoft.medical.entities.Patient;
import com.jjsoft.medical.entities.User;
import com.jjsoft.medical.repositories.PatientRepository;
import com.jjsoft.medical.repositories.UserRepository;
import com.jjsoft.medical.services.PatientService;
import com.jjsoft.medical.services.UserService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@AllArgsConstructor
@Slf4j
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        log.info("Criando paciente com nome: {}", patientRequestDTO.getName());

        Patient user = buildPatientFromDTO(patientRequestDTO);

        Patient savedPatient = savePatient(user);

        log.info("paciente criado com id: {}", savedPatient.getId());

        return buildResponseDTO(savedPatient);
    }

    private Patient buildPatientFromDTO(PatientRequestDTO dto) {
        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setBirthday(dto.getBirthday());
        patient.setUser(getUserById(dto.getUser_id()));
        patient.setObservations(dto.getObservations());
        return patient;
    }

    private User getUserById(UUID userId) {
        return this.userRepository.getReferenceById(userId);
    }

    private Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    private PatientResponseDTO buildResponseDTO(Patient patient) {
        return PatientResponseDTO.builder()
                .name(patient.getName())
                .birthday(patient.getBirthday())
                .observations(patient.getObservations())
                .build();
    }
}
