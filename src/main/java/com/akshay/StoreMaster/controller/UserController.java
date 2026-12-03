package com.akshay.StoreMaster.controller;

import com.akshay.StoreMaster.dto.AuthResponseDTO;
import com.akshay.StoreMaster.dto.UserLoginDTO;
import com.akshay.StoreMaster.dto.UserRegistrationDTO;
import com.akshay.StoreMaster.dto.UserResponseDTO;
import com.akshay.StoreMaster.entity.User;
import com.akshay.StoreMaster.security.JwtService;
import com.akshay.StoreMaster.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping(value = "/register", consumes = "application/json", produces = "application/json")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody UserRegistrationDTO dto) {
        UserResponseDTO created = userService.registerUser(dto);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        log.info("User registered successfully: {}", created.getId());
        return ResponseEntity.created(location).body(created);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody UserLoginDTO userLoginDTO) {
        User user = userService.login(userLoginDTO);
        String token = jwtService.generateToken(user);
        log.info("User logged in successfully: {}", user.getEmail());
        return ResponseEntity.ok(new AuthResponseDTO(token, "Bearer"));
    }
}

