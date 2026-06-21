package com.estudo.junitmockito.controller;


import com.estudo.junitmockito.dto.UserResponseDTO;
import com.estudo.junitmockito.dto.UserUpdateEmailRequestDTO;
import com.estudo.junitmockito.dto.UserUpdatePassRequestDTO;
import com.estudo.junitmockito.models.User;
import com.estudo.junitmockito.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findById(@PathVariable UUID id) {
        return userService.findById(id)
                .map(UserResponseDTO::toResponse)
                .<ResponseEntity<UserResponseDTO>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> findAll(){
        List<UserResponseDTO> users = userService.findAll()
                .stream()
                .map(UserResponseDTO::toResponse)
                .toList();

        return ResponseEntity.ok(users);
    }

    @GetMapping("/username")
    public ResponseEntity<List<UserResponseDTO>> findByUsernameContains(@RequestParam String username){
        List<UserResponseDTO> users = userService.findUsernameContains(username)
                .stream()
                .map(UserResponseDTO::toResponse)
                .toList();
        return ResponseEntity.ok(users);
    }

    @PatchMapping("/updateEmail")
    public ResponseEntity<Void> updateEmail(@RequestBody UserUpdateEmailRequestDTO dto) {
        userService.updateEmail(dto);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/updatePass")
    public ResponseEntity<Void> updatePass(@RequestBody UserUpdatePassRequestDTO dto) {
        userService.updatePassword(dto);
        return ResponseEntity.ok().build();
    }

}
