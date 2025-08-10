package com.jjsoft.medical.services;

import com.jjsoft.medical.dtos.UserRequestDTO;
import com.jjsoft.medical.dtos.UserResponseDTO;

import java.util.UUID;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO userRequestDTO);
    UserResponseDTO getUserById(UUID id);
}
