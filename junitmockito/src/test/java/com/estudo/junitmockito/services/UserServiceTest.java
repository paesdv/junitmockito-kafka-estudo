package com.estudo.junitmockito.services;

import com.estudo.junitmockito.dto.UserUpdatePassRequestDTO;
import com.estudo.junitmockito.models.User;
import com.estudo.junitmockito.models.enums.Roles;
import com.estudo.junitmockito.repository.UserRepository;
import com.estudo.junitmockito.service.UserService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @InjectMocks
    UserService userService;

    @Test
    void deveRetornarUser(){
        
        UUID id = UUID.randomUUID();
        User user = new User();
        user.setId(id);
        user.setUsername("username");
        user.setPassword("password");
        user.setEmail("email");

        when(userRepository.findById(id)).thenReturn(Optional.of(user));

        Optional<User> result = userService.findById(id);

        assertTrue(result.isPresent());
        assertEquals(user, result.get());

    }

    @Test
    void deveAtualizarSenhaComSucesso(){
        User user = User.builder()
                .id(UUID.randomUUID())
                .username("joão")
                .email("joao@hotmail.com")
                .password("senhaEncripitada")
                .role(Roles.CUSTOMER)
                .build();

        UserUpdatePassRequestDTO dto = new UserUpdatePassRequestDTO("senhaAtual", "novaSenha");

        Authentication authentication = mock(Authentication.class);
        SecurityContext securityContext = mock(SecurityContext.class);
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(user);
        SecurityContextHolder.setContext(securityContext);

        when(passwordEncoder.matches(dto.password(), user.getPassword())).thenReturn(true);
        when(passwordEncoder.encode(dto.newPassword())).thenReturn("novaSenhaEncriptada");

        userService.updatePassword(dto);

        verify(userRepository).save(user);
        assertEquals("novaSenhaEncriptada", user.getPassword());
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }


}