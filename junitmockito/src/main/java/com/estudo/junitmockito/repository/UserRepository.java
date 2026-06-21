package com.estudo.junitmockito.repository;

import com.estudo.junitmockito.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    List<User>  findByUsernameContains(String username);
    boolean existsByEmail(String email);
}
