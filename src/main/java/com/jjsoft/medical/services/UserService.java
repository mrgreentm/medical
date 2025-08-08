package com.jjsoft.medical.services;

import com.jjsoft.medical.dtos.UserRequestDTO;
import com.jjsoft.medical.dtos.UserResponseDTO;

public interface UserService {
    UserResponseDTO createUser(UserRequestDTO userRequestDTO);
}
