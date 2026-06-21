package com.estudo.junitmockito.dto;

import java.util.UUID;

public record CreateUserRequestDTO(String name, String email, String password) {
}
