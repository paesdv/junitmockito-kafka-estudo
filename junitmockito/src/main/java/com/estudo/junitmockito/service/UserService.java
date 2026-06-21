package com.estudo.junitmockito.service;

import com.estudo.junitmockito.dto.UserUpdateEmailRequestDTO;
import com.estudo.junitmockito.dto.UserUpdatePassRequestDTO;
import com.estudo.junitmockito.models.User;
import com.estudo.junitmockito.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public Optional<User> findById(UUID id) {
        return userRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<User> findUsernameContains(String name) {
        return userRepository.findByUsernameContains(name);
    }

    @Transactional
    public void updateEmail(UserUpdateEmailRequestDTO dto) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new RuntimeException("Senha incorreta.");
        }
        if(userRepository.existsByEmail(dto.novoEmail())){
            throw new RuntimeException("Email já cadastrado.");
        }

        user.setEmail(dto.novoEmail());
        userRepository.save(user);
    }

    @Transactional
    public void updatePassword(UserUpdatePassRequestDTO dto) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new RuntimeException("Passwords do not match");
        }
        user.setPassword(passwordEncoder.encode(dto.newPassword()));
        userRepository.save(user);
    }

    

}
