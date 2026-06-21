package com.estudo.junitmockito.controller;

import com.estudo.junitmockito.dto.CreateUserRequestDTO;
import com.estudo.junitmockito.dto.LoginRequestDTO;
import com.estudo.junitmockito.dto.TokenResponseDTO;
import com.estudo.junitmockito.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody @Valid CreateUserRequestDTO dto) {
        authService.registerUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Registro realizado com sucesso!");
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> login(@RequestBody @Valid LoginRequestDTO dto) {
        TokenResponseDTO token =  authService.login(dto);

        return ResponseEntity.ok(token);
    }
}
