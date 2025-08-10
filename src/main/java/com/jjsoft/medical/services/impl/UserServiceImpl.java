package com.jjsoft.medical.services.impl;

import com.jjsoft.medical.dtos.PatientResponseDTO;
import com.jjsoft.medical.dtos.UserRequestDTO;
import com.jjsoft.medical.dtos.UserResponseDTO;
import com.jjsoft.medical.entities.Patient;
import com.jjsoft.medical.entities.User;
import com.jjsoft.medical.repositories.UserRepository;
import com.jjsoft.medical.services.UserService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        log.info("Criando usuário com email: {}", userRequestDTO.getEmail());

        User user = buildUserFromDTO(userRequestDTO);

        User savedUser = saveUser(user);

        log.info("Usuário criado com id: {}", savedUser.getId());

        return buildResponseDTO(savedUser);
    }

    @Override
    public UserResponseDTO getUserById(UUID id) {
        User user = userRepository.getReferenceById(id);
        return buildResponseDTO(user);
    }

    private User buildUserFromDTO(UserRequestDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return user;
    }

    private User saveUser(User user) {
        return userRepository.save(user);
    }

    private UserResponseDTO buildResponseDTO(User user) {
        return UserResponseDTO.builder()
                .email(user.getEmail())
                .name(user.getName())
                .patients(buildResponseDTO(user.getPatients()))
                .build();
    }

    private List<PatientResponseDTO> buildResponseDTO(List<Patient> patients) {
        List<PatientResponseDTO> patientsList = new ArrayList<>(List.of());
        patients.forEach(patient->{
            patientsList.add(
                    PatientResponseDTO.builder()
                            .name(patient.getName())
                            .birthday(patient.getBirthday())
                            .observations(patient.getObservations())
                            .build()
            );
        });
        return patientsList;
    }
}
