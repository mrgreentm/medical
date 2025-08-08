package com.jjsoft.medical.controllers;

import com.jjsoft.medical.dtos.UserRequestDTO;
import com.jjsoft.medical.dtos.UserResponseDTO;
import com.jjsoft.medical.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public UserResponseDTO createUser(
            @RequestBody UserRequestDTO userRequestDTO
            ) {
        return userService.createUser(userRequestDTO);
    }
}
