package com.jjsoft.medical.controllers;

import com.jjsoft.medical.dtos.UserRequestDTO;
import com.jjsoft.medical.dtos.UserResponseDTO;
import com.jjsoft.medical.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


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

    @GetMapping(path = "/{id}")
    public UserResponseDTO getUser(@PathVariable("id") UUID id) {
        return userService.getUserById(id);
    }
}
