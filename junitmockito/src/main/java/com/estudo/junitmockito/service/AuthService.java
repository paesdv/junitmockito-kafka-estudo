package com.estudo.junitmockito.service;

import com.estudo.junitmockito.config.TokenProvider;
import com.estudo.junitmockito.dto.CreateUserRequestDTO;
import com.estudo.junitmockito.dto.LoginRequestDTO;
import com.estudo.junitmockito.dto.TokenResponseDTO;
import com.estudo.junitmockito.dto.UserResponseDTO;
import com.estudo.junitmockito.events.NotificationEventPublisher;
import com.estudo.junitmockito.events.dto.NotificationEvent;
import com.estudo.junitmockito.models.User;
import com.estudo.junitmockito.models.enums.Roles;
import com.estudo.junitmockito.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final NotificationEventPublisher eventPublisher;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;
    @Value("${jwt.expiration}")
    private long expiration;

    @Transactional
    public User registerUser(CreateUserRequestDTO dto) {
        if(userRepository.findByEmail(dto.email()).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        User savedUser = userRepository.saveAndFlush(User.builder()
                .username(dto.name())
                .email(dto.email())
                .password(passwordEncoder.encode(dto.password()))
                .role(Roles.CUSTOMER)
                .build()
        );

        NotificationEvent notificationEvent = new NotificationEvent(
                savedUser.getId(),
                savedUser.getEmail(),
                "Bem-vindo!",
                "Olá " + savedUser.getUsername() + ", seu cadastro foi confirmado!"
        );
        eventPublisher.publish(notificationEvent);

        return savedUser;
    }

    public TokenResponseDTO login(LoginRequestDTO dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.email(), dto.password()));

        String token = tokenProvider.gerarToken(authentication);

        return new TokenResponseDTO(token, expiration);
    }



}
