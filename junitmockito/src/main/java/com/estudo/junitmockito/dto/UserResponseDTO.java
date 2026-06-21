package com.estudo.junitmockito.dto;

import com.estudo.junitmockito.models.User;

import java.util.UUID;

public record UserResponseDTO(UUID id, String name, String email) {

    public static UserResponseDTO toResponse(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );
    }

}
